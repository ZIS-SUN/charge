package com.evcharge.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.entity.ChargeRate;
import com.evcharge.entity.Pile;
import com.evcharge.entity.User;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 管理员服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class AdminService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private StationMapper stationMapper;

    @Autowired
    private PileMapper pileMapper;

    @Autowired
    private ChargeRateMapper chargeRateMapper;

    /**
     * 获取仪表盘统计数据
     */
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userMapper.selectCount(null));
        stats.put("totalOrders", orderMapper.selectCount(null));
        stats.put("totalStations", stationMapper.selectCount(null));
        stats.put("totalPiles", pileMapper.selectCount(null));
        return stats;
    }

    /**
     * 分页查询用户
     */
    public Page<User> pageUsers(int page, int size) {
        return userMapper.selectPage(new Page<>(page, size), null);
    }

    /**
     * 更新用户状态
     */
    public void updateUserStatus(Long userId, Integer status) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        user.setStatus(status);
        userMapper.updateById(user);
    }

    /**
     * 查询所有充电桩
     */
    public java.util.List<Pile> listAllPiles() {
        return pileMapper.selectList(null);
    }

    /**
     * 更新充电桩状态
     */
    public void updatePileStatus(Long pileId, String status) {
        Pile pile = pileMapper.selectById(pileId);
        if (pile == null) {
            throw new BusinessException(404, "充电桩不存在");
        }
        pileMapper.updateStatus(pileId, status);
    }

    /**
     * 获取费率列表
     */
    public Object listRates() {
        return chargeRateMapper.selectList(null);
    }

    /**
     * 更新费率
     */
    public void updateRate(ChargeRate rate) {
        chargeRateMapper.updateById(rate);
    }
}



