package com.evcharge.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.common.Result;
import com.evcharge.entity.Order;
import com.evcharge.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理员-订单管理控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员-订单管理")
@RestController
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    private OrderService orderService;

    @ApiOperation("分页查询订单")
    @GetMapping
    public Result<Page<Order>> pageOrders(@RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        Page<Order> orderPage = orderService.pageOrders(page, size);
        return Result.success(orderPage);
    }
}
