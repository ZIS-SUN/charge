package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.ChargeRate;
import org.apache.ibatis.annotations.Mapper;

/**
 * 充电费率Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface ChargeRateMapper extends BaseMapper<ChargeRate> {
}
