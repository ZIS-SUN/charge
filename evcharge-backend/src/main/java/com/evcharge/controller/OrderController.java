package com.evcharge.controller;

import com.evcharge.common.Result;
import com.evcharge.dto.StartChargingDTO;
import com.evcharge.dto.StopChargingDTO;
import com.evcharge.entity.Order;
import com.evcharge.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 充电订单控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "充电订单")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @ApiOperation("开始充电")
    @PostMapping("/start")
    public Result<String> startCharging(@RequestAttribute("userId") Long userId,
                                        @Validated @RequestBody StartChargingDTO dto) {
        String orderNo = orderService.startCharging(userId, dto);
        return Result.success("充电已开始，订单号：" + orderNo, orderNo);
    }

    @ApiOperation("停止充电")
    @PostMapping("/stop")
    public Result<Void> stopCharging(@RequestAttribute("userId") Long userId,
                                     @Validated @RequestBody StopChargingDTO dto) {
        orderService.stopCharging(userId, dto);
        return Result.success("充电已结束");
    }

    @ApiOperation("查询我的订单")
    @GetMapping("/my")
    public Result<List<Order>> listMyOrders(@RequestAttribute("userId") Long userId) {
        List<Order> orders = orderService.listMyOrders(userId);
        return Result.success(orders);
    }
}
