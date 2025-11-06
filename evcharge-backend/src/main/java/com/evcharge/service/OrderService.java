package com.evcharge.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.dto.StartChargingDTO;
import com.evcharge.dto.StopChargingDTO;
import com.evcharge.entity.Order;
import com.evcharge.entity.Pile;
import com.evcharge.entity.User;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.OrderMapper;
import com.evcharge.mapper.PileMapper;
import com.evcharge.mapper.StationMapper;
import com.evcharge.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private PileMapper pileMapper;

    @Autowired
    private StationMapper stationMapper;

    @Autowired
    private UserMapper userMapper;

    /**
     * 开始充电
     */
    @Transactional(rollbackFor = Exception.class)
    public String startCharging(Long userId, StartChargingDTO dto) {
        // 校验充电桩状态
        Pile pile = pileMapper.selectById(dto.getPileId());
        if (pile == null) {
            throw new BusinessException(404, "充电桩不存在");
        }
        if (!"空闲".equals(pile.getStatus())) {
            throw new BusinessException(20001, "该充电桩不可用");
        }

        // 校验用户余额
        User user = userMapper.selectById(userId);
        if (user.getBalance().compareTo(BigDecimal.valueOf(1)) < 0) {
            throw new BusinessException(20002, "余额不足，请先充值");
        }

        // 检查用户是否有进行中的订单
        Order existOrder = orderMapper.selectOne(new LambdaQueryWrapper<Order>()
                .eq(Order::getUserId, userId)
                .eq(Order::getStatus, "充电中"));
        if (existOrder != null) {
            throw new BusinessException(20003, "您有正在进行的充电订单");
        }

        // 创建订单
        String orderNo = "ORD" + System.currentTimeMillis();
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setPileId(dto.getPileId());
        order.setStationId(pile.getStationId());
        order.setStatus("充电中");
        order.setStartTime(LocalDateTime.now());
        order.setPowerUsed(BigDecimal.ZERO);
        order.setPrice(BigDecimal.ZERO);
        orderMapper.insert(order);

        // 更新充电桩状态
        pileMapper.updateStatus(dto.getPileId(), "充电中");

        // 减少充电站可用桩数
        stationMapper.decreaseAvailablePiles(pile.getStationId());

        return orderNo;
    }

    /**
     * 停止充电
     */
    @Transactional(rollbackFor = Exception.class)
    public void stopCharging(Long userId, StopChargingDTO dto) {
        // 查询订单
        Order order = orderMapper.selectOne(new LambdaQueryWrapper<Order>()
                .eq(Order::getOrderNo, dto.getOrderNo())
                .eq(Order::getUserId, userId));

        if (order == null) {
            throw new BusinessException(404, "订单不存在");
        }

        if (!"充电中".equals(order.getStatus())) {
            throw new BusinessException(400, "订单状态不正确");
        }

        // 计算费用（简化计算：1元/度）
        BigDecimal price = dto.getPowerUsed().multiply(BigDecimal.ONE);
        
        // 更新订单
        order.setPowerUsed(dto.getPowerUsed());
        order.setPrice(price);
        order.setStatus("已完成");
        order.setEndTime(LocalDateTime.now());
        orderMapper.updateById(order);

        // 扣除余额
        int result = userMapper.decreaseBalance(userId, price);
        if (result == 0) {
            throw new BusinessException(20002, "余额不足");
        }

        // 释放充电桩
        pileMapper.updateStatus(order.getPileId(), "空闲");

        // 增加充电站可用桩数
        stationMapper.increaseAvailablePiles(order.getStationId());
    }

    /**
     * 查询我的订单
     */
    public List<Order> listMyOrders(Long userId) {
        return orderMapper.selectList(new LambdaQueryWrapper<Order>()
                .eq(Order::getUserId, userId)
                .orderByDesc(Order::getCreateTime));
    }

    /**
     * 分页查询所有订单（管理员）
     */
    public Page<Order> pageOrders(int page, int size) {
        return orderMapper.selectPage(new Page<>(page, size),
                new LambdaQueryWrapper<Order>()
                        .orderByDesc(Order::getCreateTime));
    }
}
