package com.evcharge.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.common.Result;
import com.evcharge.entity.Feedback;
import com.evcharge.service.FeedbackService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 管理员-反馈管理控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员-反馈管理")
@RestController
@RequestMapping("/admin/feedback")
public class AdminFeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @ApiOperation("分页查询反馈")
    @GetMapping
    public Result<Page<Feedback>> pageFeedbacks(@RequestParam(defaultValue = "1") int page,
                                                @RequestParam(defaultValue = "10") int size) {
        Page<Feedback> feedbackPage = feedbackService.pageFeedbacks(page, size);
        return Result.success(feedbackPage);
    }

    @ApiOperation("回复反馈")
    @PutMapping("/{id}/reply")
    public Result<Void> replyFeedback(@PathVariable Long id,
                                      @RequestParam String reply) {
        feedbackService.replyFeedback(id, reply);
        return Result.success("回复成功");
    }
}
