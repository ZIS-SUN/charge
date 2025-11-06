package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.Order;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {
}
