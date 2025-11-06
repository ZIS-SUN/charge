package com.evcharge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 充电订单实体类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
@TableName("`order`")
public class Order {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单号
     */
    private String orderNo;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 充电桩ID
     */
    private Long pileId;

    /**
     * 充电站ID
     */
    private Long stationId;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 用电量(kWh)
     */
    private BigDecimal powerUsed;

    /**
     * 费用
     */
    private BigDecimal price;

    /**
     * 状态：未开始/充电中/已完成/已取消
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
