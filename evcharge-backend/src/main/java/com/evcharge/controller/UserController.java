package com.evcharge.controller;

import com.evcharge.common.Result;
import com.evcharge.entity.User;
import com.evcharge.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "用户信息")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @ApiOperation("获取个人信息")
    @GetMapping("/profile")
    public Result<User> getProfile(@RequestAttribute("userId") Long userId) {
        User user = userService.getUserProfile(userId);
        return Result.success(user);
    }
}
