package com.evcharge.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单VO
 */
@Data
public class OrderVO {
    
    private Long id;
    
    private String orderNo;
    
    private Long userId;
    
    private Long pileId;
    
    private String pileCode;
    
    private Long stationId;
    
    private String stationName;
    
    private LocalDateTime startTime;
    
    private LocalDateTime endTime;
    
    private BigDecimal powerUsed;
    
    private BigDecimal price;
    
    private String status;
    
    private LocalDateTime createTime;
}

