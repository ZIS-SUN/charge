package com.evcharge.controller;

import com.evcharge.common.Result;
import com.evcharge.entity.Pile;
import com.evcharge.entity.Station;
import com.evcharge.service.StationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 充电站控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "充电站管理")
@RestController
@RequestMapping("/api/stations")
public class StationController {

    @Autowired
    private StationService stationService;

    @ApiOperation("查询充电站列表")
    @GetMapping
    public Result<List<Station>> listStations() {
        List<Station> stations = stationService.listStations();
        return Result.success(stations);
    }

    @ApiOperation("查询充电站详情")
    @GetMapping("/{id}")
    public Result<Station> getStation(@PathVariable Long id) {
        Station station = stationService.getStation(id);
        return Result.success(station);
    }

    @ApiOperation("查询充电站的充电桩列表")
    @GetMapping("/{id}/piles")
    public Result<List<Pile>> listPiles(@PathVariable Long id) {
        List<Pile> piles = stationService.listPilesByStation(id);
        return Result.success(piles);
    }
}
