package com.evcharge.controller;

import com.evcharge.common.Result;
import com.evcharge.dto.RechargeDTO;
import com.evcharge.service.BalanceService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 钱包控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "钱包管理")
@RestController
@RequestMapping("/api/balance")
public class BalanceController {

    @Autowired
    private BalanceService balanceService;

    @ApiOperation("钱包充值")
    @PostMapping("/recharge")
    public Result<Void> recharge(@RequestAttribute("userId") Long userId,
                                 @Validated @RequestBody RechargeDTO dto) {
        balanceService.recharge(userId, dto);
        return Result.success("充值成功");
    }
}
