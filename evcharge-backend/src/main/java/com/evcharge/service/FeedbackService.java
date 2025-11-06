package com.evcharge.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.dto.FeedbackDTO;
import com.evcharge.entity.Feedback;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.FeedbackMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 反馈服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class FeedbackService {

    @Autowired
    private FeedbackMapper feedbackMapper;

    /**
     * 提交反馈
     */
    public void submitFeedback(Long userId, FeedbackDTO dto) {
        Feedback feedback = new Feedback();
        feedback.setUserId(userId);
        feedback.setContent(dto.getContent());
        feedback.setStatus("待处理");
        feedbackMapper.insert(feedback);
    }

    /**
     * 查询用户反馈列表
     */
    public List<Feedback> listUserFeedbacks(Long userId) {
        return feedbackMapper.selectList(new LambdaQueryWrapper<Feedback>()
                .eq(Feedback::getUserId, userId)
                .orderByDesc(Feedback::getCreateTime));
    }

    /**
     * 分页查询所有反馈（管理员）
     */
    public Page<Feedback> pageFeedbacks(int page, int size) {
        return feedbackMapper.selectPage(new Page<>(page, size),
                new LambdaQueryWrapper<Feedback>()
                        .orderByDesc(Feedback::getCreateTime));
    }

    /**
     * 回复反馈
     */
    public void replyFeedback(Long feedbackId, String reply) {
        Feedback feedback = feedbackMapper.selectById(feedbackId);
        if (feedback == null) {
            throw new BusinessException(404, "反馈不存在");
        }
        feedback.setReply(reply);
        feedback.setStatus("已处理");
        feedbackMapper.updateById(feedback);
    }
}
