package com.neteasy.manager.controller;

import java.util.List;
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
import com.neteasy.manager.domain.SydneySuburb;
import com.neteasy.manager.service.ISydneySuburbService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;

/**
 * 悉尼suburbController
 * 
 * @author zyuge
 * @date 2025-09-18
 */
@RestController
@RequestMapping("/manager/sydneySuburb")
public class SydneySuburbController extends BaseController
{
    @Autowired
    private ISydneySuburbService sydneySuburbService;

    @Anonymous
    @GetMapping("/name")
    public TableDataInfo getMelbourneSuburbList()
    {
        List<String> list = sydneySuburbService.selectSydneySuburbListOnlyName();
        return getDataTable(list);
    }

    /**
     * 查询悉尼suburb列表
     */
    @PreAuthorize("@ss.hasPermi('manager:sydneySuburb:list')")
    @GetMapping("/list")
    public TableDataInfo list(SydneySuburb sydneySuburb)
    {
        startPage();
        List<SydneySuburb> list = sydneySuburbService.selectSydneySuburbList(sydneySuburb);
        return getDataTable(list);
    }

    /**
     * 导出悉尼suburb列表
     */
    @PreAuthorize("@ss.hasPermi('manager:sydneySuburb:export')")
    @Log(title = "悉尼suburb", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SydneySuburb sydneySuburb)
    {
        List<SydneySuburb> list = sydneySuburbService.selectSydneySuburbList(sydneySuburb);
        ExcelUtil<SydneySuburb> util = new ExcelUtil<SydneySuburb>(SydneySuburb.class);
        util.exportExcel(response, list, "悉尼suburb数据");
    }

    /**
     * 获取悉尼suburb详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:sydneySuburb:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sydneySuburbService.selectSydneySuburbById(id));
    }

    /**
     * 新增悉尼suburb
     */
    @PreAuthorize("@ss.hasPermi('manager:sydneySuburb:add')")
    @Log(title = "悉尼suburb", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SydneySuburb sydneySuburb)
    {
        return toAjax(sydneySuburbService.insertSydneySuburb(sydneySuburb));
    }

    /**
     * 修改悉尼suburb
     */
    @PreAuthorize("@ss.hasPermi('manager:sydneySuburb:edit')")
    @Log(title = "悉尼suburb", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SydneySuburb sydneySuburb)
    {
        return toAjax(sydneySuburbService.updateSydneySuburb(sydneySuburb));
    }

    /**
     * 删除悉尼suburb
     */
    @PreAuthorize("@ss.hasPermi('manager:sydneySuburb:remove')")
    @Log(title = "悉尼suburb", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sydneySuburbService.deleteSydneySuburbByIds(ids));
    }
}
