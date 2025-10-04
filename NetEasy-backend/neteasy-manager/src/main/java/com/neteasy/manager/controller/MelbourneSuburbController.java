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
import com.neteasy.manager.domain.MelbourneSuburb;
import com.neteasy.manager.service.IMelbourneSuburbService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;

/**
 * 墨尔本suburbController
 * 
 * @author zyuge
 * @date 2025-09-18
 */
@RestController
@RequestMapping("/manager/melbourneSuburb")
public class MelbourneSuburbController extends BaseController
{
    @Autowired
    private IMelbourneSuburbService melbourneSuburbService;

    @Anonymous
    @GetMapping("/name")
    public TableDataInfo getMelbourneSuburbList()
    {
        List<String> list = melbourneSuburbService.selectMelbourneSuburbListOnlyName();
        return getDataTable(list);
    }

    /**
     * 查询墨尔本suburb列表
     */
    @PreAuthorize("@ss.hasPermi('manager:melbourneSuburb:list')")
    @GetMapping("/list")
    public TableDataInfo list(MelbourneSuburb melbourneSuburb)
    {
        startPage();
        List<MelbourneSuburb> list = melbourneSuburbService.selectMelbourneSuburbList(melbourneSuburb);
        return getDataTable(list);
    }

    /**
     * 导出墨尔本suburb列表
     */
    @PreAuthorize("@ss.hasPermi('manager:melbourneSuburb:export')")
    @Log(title = "墨尔本suburb", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MelbourneSuburb melbourneSuburb)
    {
        List<MelbourneSuburb> list = melbourneSuburbService.selectMelbourneSuburbList(melbourneSuburb);
        ExcelUtil<MelbourneSuburb> util = new ExcelUtil<MelbourneSuburb>(MelbourneSuburb.class);
        util.exportExcel(response, list, "墨尔本suburb数据");
    }

    /**
     * 获取墨尔本suburb详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:melbourneSuburb:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(melbourneSuburbService.selectMelbourneSuburbById(id));
    }

    /**
     * 新增墨尔本suburb
     */
    @PreAuthorize("@ss.hasPermi('manager:melbourneSuburb:add')")
    @Log(title = "墨尔本suburb", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MelbourneSuburb melbourneSuburb)
    {
        return toAjax(melbourneSuburbService.insertMelbourneSuburb(melbourneSuburb));
    }

    /**
     * 修改墨尔本suburb
     */
    @PreAuthorize("@ss.hasPermi('manager:melbourneSuburb:edit')")
    @Log(title = "墨尔本suburb", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MelbourneSuburb melbourneSuburb)
    {
        return toAjax(melbourneSuburbService.updateMelbourneSuburb(melbourneSuburb));
    }

    /**
     * 删除墨尔本suburb
     */
    @PreAuthorize("@ss.hasPermi('manager:melbourneSuburb:remove')")
    @Log(title = "墨尔本suburb", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(melbourneSuburbService.deleteMelbourneSuburbByIds(ids));
    }
}
