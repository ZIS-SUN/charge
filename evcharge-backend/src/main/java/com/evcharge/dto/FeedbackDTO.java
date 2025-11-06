package com.evcharge.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 用户反馈请求DTO
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
public class FeedbackDTO {

    @NotBlank(message = "反馈内容不能为空")
    private String content;
}



