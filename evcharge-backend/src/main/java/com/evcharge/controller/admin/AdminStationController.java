package com.evcharge.controller.admin;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.evcharge.common.Result;
import com.evcharge.dto.StationDTO;
import com.evcharge.entity.Station;
import com.evcharge.service.StationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 管理员-充电站管理控制器
 *
 * @author evcharge
 * @since 2025-11-05
 */
@Api(tags = "管理员-充电站管理")
@RestController
@RequestMapping("/admin/stations")
public class AdminStationController {

    @Autowired
    private StationService stationService;

    @ApiOperation("分页查询充电站")
    @GetMapping
    public Result<Page<Station>> pageStations(@RequestParam(defaultValue = "1") int page,
                                              @RequestParam(defaultValue = "10") int size) {
        Page<Station> stationPage = stationService.pageStations(page, size);
        return Result.success(stationPage);
    }

    @ApiOperation("新增充电站")
    @PostMapping
    public Result<Void> addStation(@Validated @RequestBody StationDTO dto) {
        stationService.addStation(dto);
        return Result.success("充电站创建成功");
    }

    @ApiOperation("更新充电站")
    @PutMapping("/{id}")
    public Result<Void> updateStation(@PathVariable Long id,
                                      @Validated @RequestBody StationDTO dto) {
        stationService.updateStation(id, dto);
        return Result.success("充电站更新成功");
    }

    @ApiOperation("删除充电站")
    @DeleteMapping("/{id}")
    public Result<Void> deleteStation(@PathVariable Long id) {
        stationService.deleteStation(id);
        return Result.success("充电站删除成功");
    }
}
