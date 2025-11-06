package com.evcharge.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 开始充电请求DTO
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
public class StartChargingDTO {

    @NotNull(message = "充电桩ID不能为空")
    private Long pileId;
}



