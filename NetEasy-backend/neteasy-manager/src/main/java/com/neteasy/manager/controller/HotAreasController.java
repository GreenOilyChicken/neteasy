package com.neteasy.manager.controller;

import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;

import com.neteasy.common.annotation.Anonymous;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.neteasy.common.annotation.Log;
import com.neteasy.common.core.controller.BaseController;
import com.neteasy.common.core.domain.AjaxResult;
import com.neteasy.common.enums.BusinessType;
import com.neteasy.manager.domain.HotAreas;
import com.neteasy.manager.service.IHotAreasService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;

/**
 * 热门区域Controller
 * 
 * @author zyuge
 * @date 2025-10-02
 */
@RestController
@RequestMapping("/manager/hotAreas")
public class HotAreasController extends BaseController
{
    @Autowired
    private IHotAreasService hotAreasService;

    @Anonymous
    @GetMapping("/front/list/{city}")
    public TableDataInfo listWithFrontend(@PathVariable String city)
    {
        HotAreas h = new HotAreas();
        h.setIsActive(1);
        h.setCity(city);
        List<String> list = hotAreasService.selectHotAreasList(h).stream()
                .map(HotAreas::getName)
                .collect(Collectors.toList());;
        return getDataTable(list);
    }

    /**
     * 查询热门区域列表
     */
    @PreAuthorize("@ss.hasPermi('manager:hotAreas:list')")
    @GetMapping("/list")
    public TableDataInfo list(HotAreas hotAreas)
    {
        startPage();
        List<HotAreas> list = hotAreasService.selectHotAreasList(hotAreas);
        return getDataTable(list);
    }

    /**
     * 导出热门区域列表
     */
    @PreAuthorize("@ss.hasPermi('manager:hotAreas:export')")
    @Log(title = "热门区域", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HotAreas hotAreas)
    {
        List<HotAreas> list = hotAreasService.selectHotAreasList(hotAreas);
        ExcelUtil<HotAreas> util = new ExcelUtil<HotAreas>(HotAreas.class);
        util.exportExcel(response, list, "热门区域数据");
    }

    /**
     * 获取热门区域详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:hotAreas:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(hotAreasService.selectHotAreasById(id));
    }

    /**
     * 新增热门区域
     */
    @PreAuthorize("@ss.hasPermi('manager:hotAreas:add')")
    @Log(title = "热门区域", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HotAreas hotAreas)
    {
        return toAjax(hotAreasService.insertHotAreas(hotAreas));
    }

    /**
     * 修改热门区域
     */
    @PreAuthorize("@ss.hasPermi('manager:hotAreas:edit')")
    @Log(title = "热门区域", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HotAreas hotAreas)
    {
        return toAjax(hotAreasService.updateHotAreas(hotAreas));
    }

    /**
     * 删除热门区域
     */
    @PreAuthorize("@ss.hasPermi('manager:hotAreas:remove')")
    @Log(title = "热门区域", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(hotAreasService.deleteHotAreasByIds(ids));
    }
}
