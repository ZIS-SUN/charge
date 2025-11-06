package com.evcharge.util;

import cn.hutool.crypto.digest.BCrypt;

/**
 * 密码工具类
 *
 * @author evcharge
 * @since 2025-11-05
 */
public class PasswordUtil {

    /**
     * 加密密码
     */
    public static String encrypt(String password) {
        return BCrypt.hashpw(password);
    }

    /**
     * 验证密码
     */
    public static boolean verify(String password, String hashed) {
        return BCrypt.checkpw(password, hashed);
    }
}



