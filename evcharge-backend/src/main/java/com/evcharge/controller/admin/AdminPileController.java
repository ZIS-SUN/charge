package com.evcharge.controller.admin;

import com.evcharge.common.Result;
import com.evcharge.entity.Pile;
import com.evcharge.service.AdminService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理员-充电桩管理控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员-充电桩管理")
@RestController
@RequestMapping("/admin/piles")
public class AdminPileController {

    @Autowired
    private AdminService adminService;

    @ApiOperation("查询所有充电桩")
    @GetMapping
    public Result<List<Pile>> listAllPiles() {
        return Result.success(adminService.listAllPiles());
    }

    @ApiOperation("更新充电桩状态")
    @PutMapping("/{id}/status")
    public Result<Void> updatePileStatus(@PathVariable Long id,
                                         @RequestParam String status) {
        adminService.updatePileStatus(id, status);
        return Result.success("充电桩状态更新成功");
    }
}



