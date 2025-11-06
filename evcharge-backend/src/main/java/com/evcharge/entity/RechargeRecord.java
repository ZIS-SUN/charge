package com.evcharge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 钱包充值记录实体类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
@TableName("recharge_record")
public class RechargeRecord {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 充值金额
     */
    private BigDecimal amount;

    /**
     * 支付方式：支付宝/微信
     */
    private String method;

    /**
     * 状态：成功/失败
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
