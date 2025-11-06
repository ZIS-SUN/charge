package com.evcharge.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

/**
 * 停止充电请求DTO
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
public class StopChargingDTO {

    @NotBlank(message = "订单号不能为空")
    private String orderNo;

    @NotNull(message = "用电量不能为空")
    private BigDecimal powerUsed;
}



