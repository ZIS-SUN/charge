package com.evcharge.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.evcharge.entity.Station;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 充电站Mapper
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Mapper
public interface StationMapper extends BaseMapper<Station> {

    /**
     * 增加可用桩数
     */
    @Update("UPDATE station SET available_piles = available_piles + 1 WHERE id = #{stationId}")
    int increaseAvailablePiles(@Param("stationId") Long stationId);

    /**
     * 减少可用桩数
     */
    @Update("UPDATE station SET available_piles = available_piles - 1 WHERE id = #{stationId} AND available_piles > 0")
    int decreaseAvailablePiles(@Param("stationId") Long stationId);
}
