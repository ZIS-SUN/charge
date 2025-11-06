package com.evcharge.controller.admin;

import com.evcharge.common.Result;
import com.evcharge.entity.ChargeRate;
import com.evcharge.service.AdminService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 管理员-费率管理控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员-费率管理")
@RestController
@RequestMapping("/admin/rates")
public class AdminRateController {

    @Autowired
    private AdminService adminService;

    @ApiOperation("查询费率列表")
    @GetMapping
    public Result<?> listRates() {
        Object rates = adminService.listRates();
        return Result.success(rates);
    }

    @ApiOperation("更新费率")
    @PutMapping("/{id}")
    public Result<Void> updateRate(@RequestBody ChargeRate rate) {
        adminService.updateRate(rate);
        return Result.success("费率更新成功");
    }
}



