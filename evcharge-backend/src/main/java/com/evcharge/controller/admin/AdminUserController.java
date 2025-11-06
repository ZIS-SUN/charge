package com.evcharge.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.common.Result;
import com.evcharge.entity.User;
import com.evcharge.service.AdminService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 管理员-用户管理控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员-用户管理")
@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private AdminService adminService;

    @ApiOperation("分页查询用户")
    @GetMapping
    public Result<Page<User>> pageUsers(@RequestParam(defaultValue = "1") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        Page<User> userPage = adminService.pageUsers(page, size);
        return Result.success(userPage);
    }

    @ApiOperation("更新用户状态")
    @PutMapping("/{id}/status")
    public Result<Void> updateUserStatus(@PathVariable Long id,
                                         @RequestParam Integer status) {
        adminService.updateUserStatus(id, status);
        return Result.success("用户状态更新成功");
    }
}
