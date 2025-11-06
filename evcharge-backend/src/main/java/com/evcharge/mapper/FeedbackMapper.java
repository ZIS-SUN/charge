package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.Feedback;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户反馈Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface FeedbackMapper extends BaseMapper<Feedback> {
}
