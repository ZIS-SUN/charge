package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.Admin;
import org.apache.ibatis.annotations.Mapper;

/**
 * 管理员Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface AdminMapper extends BaseMapper<Admin> {
}
