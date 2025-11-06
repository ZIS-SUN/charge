package com.evcharge.controller.admin;

import com.evcharge.common.Result;
import com.evcharge.dto.LoginDTO;
import com.evcharge.dto.LoginVO;
import com.evcharge.service.AuthService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理员认证控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员认证")
@RestController
@RequestMapping("/admin/auth")
public class AdminAuthController {

    @Autowired
    private AuthService authService;

    @ApiOperation("管理员登录")
    @PostMapping("/login")
    public Result<LoginVO> login(@Validated @RequestBody LoginDTO dto) {
        LoginVO loginVO = authService.adminLogin(dto);
        return Result.success(loginVO);
    }
}
