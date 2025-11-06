package com.evcharge.controller;

import com.evcharge.common.Result;
import com.evcharge.dto.FeedbackDTO;
import com.evcharge.entity.Feedback;
import com.evcharge.service.FeedbackService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户反馈控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "用户反馈")
@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @ApiOperation("提交反馈")
    @PostMapping
    public Result<Void> submitFeedback(@RequestAttribute("userId") Long userId,
                                       @Validated @RequestBody FeedbackDTO dto) {
        feedbackService.submitFeedback(userId, dto);
        return Result.success("反馈提交成功");
    }

    @ApiOperation("查询我的反馈")
    @GetMapping("/my")
    public Result<List<Feedback>> listMyFeedbacks(@RequestAttribute("userId") Long userId) {
        List<Feedback> feedbacks = feedbackService.listUserFeedbacks(userId);
        return Result.success(feedbacks);
    }
}
