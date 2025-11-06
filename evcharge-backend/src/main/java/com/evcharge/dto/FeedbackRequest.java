package com.evcharge.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

/**
 * 反馈请求DTO
 */
@Data
public class FeedbackRequest {
    
    @NotBlank(message = "反馈内容不能为空")
    private String content;
}

