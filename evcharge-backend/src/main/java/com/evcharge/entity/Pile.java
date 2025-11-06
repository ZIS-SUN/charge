package com.evcharge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 充电桩实体类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
@TableName("pile")
public class Pile {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 所属充电站ID
     */
    private Long stationId;

    /**
     * 充电桩编号
     */
    private String code;

    /**
     * 状态：空闲/充电中/维护
     */
    private String status;

    /**
     * 功率(kW)
     */
    private BigDecimal power;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
