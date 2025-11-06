package com.evcharge.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户反馈实体类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
@TableName("feedback")
public class Feedback {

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
     * 反馈内容
     */
    private String content;

    /**
     * 回复内容
     */
    private String reply;

    /**
     * 状态：待处理/已处理
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
