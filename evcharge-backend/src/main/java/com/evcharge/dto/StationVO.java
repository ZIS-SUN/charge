package com.evcharge.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 充电站VO
 */
@Data
public class StationVO {
    
    private Long id;
    
    private String name;
    
    private String location;
    
    private Integer totalPiles;
    
    private Integer availablePiles;
    
    private Integer status;
    
    private LocalDateTime createTime;
}

