package com.evcharge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 充电费率实体类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
@TableName("charge_rate")
public class ChargeRate {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 时段：峰/平/谷
     */
    private String timePeriod;

    /**
     * 每度电价格
     */
    private BigDecimal pricePerKwh;

    /**
     * 开始小时
     */
    private Integer startHour;

    /**
     * 结束小时
     */
    private Integer endHour;

    /**
     * 状态：1-启用 0-禁用
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
