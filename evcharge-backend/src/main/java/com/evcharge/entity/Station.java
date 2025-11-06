package com.evcharge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 充电站实体类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
@TableName("station")
public class Station {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 充电站名称
     */
    private String name;

    /**
     * 位置
     */
    private String location;

    /**
     * 总桩数
     */
    private Integer totalPiles;

    /**
     * 可用桩数
     */
    private Integer availablePiles;

    /**
     * 状态：1-正常 0-维护
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
