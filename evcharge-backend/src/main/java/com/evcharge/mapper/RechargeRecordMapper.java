package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.RechargeRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 充值记录Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface RechargeRecordMapper extends BaseMapper<RechargeRecord> {
}
