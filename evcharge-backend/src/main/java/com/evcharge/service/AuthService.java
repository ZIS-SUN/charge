package com.evcharge.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.evcharge.dto.LoginDTO;
import com.evcharge.dto.LoginVO;
import com.evcharge.dto.RegisterDTO;
import com.evcharge.entity.Admin;
import com.evcharge.entity.User;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.AdminMapper;
import com.evcharge.mapper.UserMapper;
import com.evcharge.util.JwtUtil;
import com.evcharge.util.PasswordUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * 认证服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class AuthService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private JwtUtil jwtUtil;

    /**
     * 用户注册
     */
    public void register(RegisterDTO dto) {
        // 检查用户名是否存在
        User existUser = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, dto.getUsername()));
        if (existUser != null) {
            throw new BusinessException(409, "用户名已存在");
        }

        // 检查手机号是否存在
        User existPhone = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getPhone, dto.getPhone()));
        if (existPhone != null) {
            throw new BusinessException(409, "手机号已被注册");
        }

        // 创建用户
        User user = new User();
        BeanUtils.copyProperties(dto, user);
        user.setPassword(PasswordUtil.encrypt(dto.getPassword()));
        user.setBalance(BigDecimal.ZERO);
        user.setStatus(1);
        userMapper.insert(user);
    }

    /**
     * 用户登录
     */
    public LoginVO login(LoginDTO dto) {
        // 查询用户
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getUsername, dto.getUsername()));
        
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }

        // 验证密码
        if (!PasswordUtil.verify(dto.getPassword(), user.getPassword())) {
            throw new BusinessException(401, "密码错误");
        }

        // 检查用户状态
        if (user.getStatus() == 0) {
            throw new BusinessException(403, "账号已被禁用");
        }

        // 生成Token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername(), "user");

        return new LoginVO(token, user.getId(), user.getUsername(), user.getRealName());
    }

    /**
     * 管理员登录
     */
    public LoginVO adminLogin(LoginDTO dto) {
        // 查询管理员
        Admin admin = adminMapper.selectOne(new LambdaQueryWrapper<Admin>()
                .eq(Admin::getUsername, dto.getUsername()));
        
        if (admin == null) {
            throw new BusinessException(404, "管理员不存在");
        }

        // 验证密码
        if (!PasswordUtil.verify(dto.getPassword(), admin.getPassword())) {
            throw new BusinessException(401, "密码错误");
        }

        // 检查状态
        if (admin.getStatus() == 0) {
            throw new BusinessException(403, "账号已被禁用");
        }

        // 生成Token
        String token = jwtUtil.generateToken(admin.getId(), admin.getUsername(), "admin");

        return new LoginVO(token, admin.getId(), admin.getUsername(), admin.getRealName());
    }
}
