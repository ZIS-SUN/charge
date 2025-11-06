package com.evcharge.dto;

import lombok.Data;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 充电站管理DTO
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Data
public class StationDTO {

    @NotBlank(message = "充电站名称不能为空")
    private String name;

    @NotBlank(message = "位置不能为空")
    private String location;

    @NotNull(message = "总桩数不能为空")
    @Min(value = 1, message = "总桩数至少为1")
    private Integer totalPiles;
}



