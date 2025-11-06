package com.evcharge.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

/**
 * 启动充电请求DTO
 */
@Data
public class StartChargingRequest {
    
    @NotNull(message = "充电桩ID不能为空")
    private Long pileId;
}

