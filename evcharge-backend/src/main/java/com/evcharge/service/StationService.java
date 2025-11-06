package com.evcharge.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.dto.StationDTO;
import com.evcharge.entity.Pile;
import com.evcharge.entity.Station;
import com.evcharge.exception.BusinessException;
import com.evcharge.mapper.PileMapper;
import com.evcharge.mapper.StationMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 充电站服务
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Service
public class StationService {

    @Autowired
    private StationMapper stationMapper;

    @Autowired
    private PileMapper pileMapper;

    /**
     * 查询所有充电站
     */
    public List<Station> listStations() {
        return stationMapper.selectList(new LambdaQueryWrapper<Station>()
                .eq(Station::getStatus, 1)
                .orderByDesc(Station::getCreateTime));
    }

    /**
     * 分页查询充电站
     */
    public Page<Station> pageStations(int page, int size) {
        return stationMapper.selectPage(new Page<>(page, size),
                new LambdaQueryWrapper<Station>()
                        .orderByDesc(Station::getCreateTime));
    }

    /**
     * 查询充电站详情
     */
    public Station getStation(Long stationId) {
        Station station = stationMapper.selectById(stationId);
        if (station == null) {
            throw new BusinessException(404, "充电站不存在");
        }
        return station;
    }

    /**
     * 查询充电站的充电桩列表
     */
    public List<Pile> listPilesByStation(Long stationId) {
        return pileMapper.selectList(new LambdaQueryWrapper<Pile>()
                .eq(Pile::getStationId, stationId)
                .orderByAsc(Pile::getCode));
    }

    /**
     * 新增充电站
     */
    @Transactional(rollbackFor = Exception.class)
    public void addStation(StationDTO dto) {
        Station station = new Station();
        BeanUtils.copyProperties(dto, station);
        station.setAvailablePiles(dto.getTotalPiles());
        station.setStatus(1);
        stationMapper.insert(station);

        // 自动创建充电桩
        for (int i = 1; i <= dto.getTotalPiles(); i++) {
            Pile pile = new Pile();
            pile.setStationId(station.getId());
            pile.setCode("P" + String.format("%03d", station.getId() * 100 + i));
            pile.setStatus("空闲");
            pile.setPower(new java.math.BigDecimal("3.5"));
            pileMapper.insert(pile);
        }
    }

    /**
     * 更新充电站
     */
    public void updateStation(Long stationId, StationDTO dto) {
        Station station = stationMapper.selectById(stationId);
        if (station == null) {
            throw new BusinessException(404, "充电站不存在");
        }
        BeanUtils.copyProperties(dto, station);
        stationMapper.updateById(station);
    }

    /**
     * 删除充电站
     */
    public void deleteStation(Long stationId) {
        stationMapper.deleteById(stationId);
    }
}
