package com.evcharge.service;

import com.evcharge.entity.User;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    /**
     * 获取用户信息
     */
    public User getUserProfile(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }
        // 清空密码
        user.setPassword(null);
        return user;
    }
}
