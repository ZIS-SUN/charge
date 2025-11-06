package com.evcharge.controller.admin;

import com.evcharge.common.Result;
import com.evcharge.service.AdminService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 管理员仪表盘控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员仪表盘")
@RestController
@RequestMapping("/admin/dashboard")
public class AdminDashboardController {

    @Autowired
    private AdminService adminService;

    @ApiOperation("获取统计数据")
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = adminService.getDashboardStats();
        return Result.success(stats);
    }
}



