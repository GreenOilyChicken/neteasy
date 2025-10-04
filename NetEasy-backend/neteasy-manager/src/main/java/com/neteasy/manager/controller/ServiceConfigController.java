package com.neteasy.manager.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.neteasy.common.annotation.Anonymous;
import com.neteasy.manager.domain.vo.ServiceConfigVo;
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
import com.neteasy.manager.domain.ServiceConfig;
import com.neteasy.manager.service.IServiceConfigService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;

/**
 * 房屋租赁配置Controller
 * 
 * @author zyuge
 * @date 2025-09-18
 */
@RestController
@RequestMapping("/manager/serviceConfig")
public class ServiceConfigController extends BaseController
{
    @Autowired
    private IServiceConfigService serviceConfigService;

    @GetMapping("/list/{type}")
    public TableDataInfo listWithFrontend(@PathVariable Long type){
        ServiceConfig serviceConfig = new ServiceConfig();
        serviceConfig.setType(type);
        List<ServiceConfigVo> list = serviceConfigService.selectServiceConfigListWithFrontend(serviceConfig);
        return getDataTable(list);
    }

    @GetMapping("/dictValue/{type}/{dictLabel}")
    public TableDataInfo listWithFrontend(@PathVariable String dictLabel, @PathVariable Long type){
        ServiceConfig serviceConfig = new ServiceConfig();
        serviceConfig.setDictLabel(dictLabel);
        serviceConfig.setType(type);

        List<ServiceConfigVo> list = serviceConfigService.selectServiceConfigListWithFrontend(serviceConfig);
        return getDataTable(list);
    }

    /**
     * 查询房屋租赁配置列表
     */
    @PreAuthorize("@ss.hasPermi('manager:ServiceConfig:list')")
    @GetMapping("/list")
    public TableDataInfo list(ServiceConfig serviceConfig)
    {
        startPage();
        List<ServiceConfig> list = serviceConfigService.selectServiceConfigList(serviceConfig);
        return getDataTable(list);
    }

    /**
     * 导出房屋租赁配置列表
     */
    @PreAuthorize("@ss.hasPermi('manager:ServiceConfig:export')")
    @Log(title = "房屋租赁配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceConfig serviceConfig)
    {
        List<ServiceConfig> list = serviceConfigService.selectServiceConfigList(serviceConfig);
        ExcelUtil<ServiceConfig> util = new ExcelUtil<ServiceConfig>(ServiceConfig.class);
        util.exportExcel(response, list, "房屋租赁配置数据");
    }

    /**
     * 获取房屋租赁配置详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:ServiceConfig:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceConfigService.selectServiceConfigById(id));
    }

    /**
     * 新增房屋租赁配置
     */
    @PreAuthorize("@ss.hasPermi('manager:ServiceConfig:add')")
    @Log(title = "房屋租赁配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServiceConfig serviceConfig)
    {
        return toAjax(serviceConfigService.insertServiceConfig(serviceConfig));
    }

    /**
     * 修改房屋租赁配置
     */
    @PreAuthorize("@ss.hasPermi('manager:ServiceConfig:edit')")
    @Log(title = "房屋租赁配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServiceConfig serviceConfig)
    {
        return toAjax(serviceConfigService.updateServiceConfig(serviceConfig));
    }

    /**
     * 删除房屋租赁配置
     */
    @PreAuthorize("@ss.hasPermi('manager:ServiceConfig:remove')")
    @Log(title = "房屋租赁配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceConfigService.deleteServiceConfigByIds(ids));
    }
}
