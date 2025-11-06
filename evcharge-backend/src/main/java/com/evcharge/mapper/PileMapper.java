package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.Pile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 充电桩Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface PileMapper extends BaseMapper<Pile> {

    /**
     * 更新充电桩状态
     */
    @Update("UPDATE pile SET status = #{status} WHERE id = #{pileId}")
    int updateStatus(@Param("pileId") Long pileId, @Param("status") String status);
}
