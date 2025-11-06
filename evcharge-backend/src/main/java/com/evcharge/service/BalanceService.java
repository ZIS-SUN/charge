package com.evcharge.service;

import com.evcharge.dto.RechargeDTO;
import com.evcharge.entity.RechargeRecord;
import com.evcharge.entity.User;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.RechargeRecordMapper;
import com.evcharge.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 钱包服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class BalanceService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RechargeRecordMapper rechargeRecordMapper;

    /**
     * 钱包充值
     */
    @Transactional(rollbackFor = Exception.class)
    public void recharge(Long userId, RechargeDTO dto) {
        // 验证用户
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException(404, "用户不存在");
        }

        // 增加余额
        int result = userMapper.increaseBalance(userId, dto.getAmount());
        if (result == 0) {
            throw new BusinessException(500, "充值失败");
        }

        // 记录充值
        RechargeRecord record = new RechargeRecord();
        record.setUserId(userId);
        record.setAmount(dto.getAmount());
        record.setMethod(dto.getMethod());
        record.setStatus("成功");
        rechargeRecordMapper.insert(record);
    }
}
