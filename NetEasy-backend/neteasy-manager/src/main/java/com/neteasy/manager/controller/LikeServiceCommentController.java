package com.neteasy.manager.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.neteasy.manager.domain.LikeServiceComment;
import com.neteasy.manager.service.ILikeServiceCommentService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;

/**
 * 评论点赞Controller
 * 
 * @author zyuge
 * @date 2025-10-03
 */
@RestController
@RequestMapping("/manager/likeServiceComment")
public class LikeServiceCommentController extends BaseController
{
    @Autowired
    private ILikeServiceCommentService likeServiceCommentService;

    /**
     * 查询评论点赞列表
     */
    @PreAuthorize("@ss.hasPermi('manager:likeServiceComment:list')")
    @GetMapping("/list")
    public TableDataInfo list(LikeServiceComment likeServiceComment)
    {
        startPage();
        List<LikeServiceComment> list = likeServiceCommentService.selectLikeServiceCommentList(likeServiceComment);
        return getDataTable(list);
    }

    /**
     * 导出评论点赞列表
     */
    @PreAuthorize("@ss.hasPermi('manager:likeServiceComment:export')")
    @Log(title = "评论点赞", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LikeServiceComment likeServiceComment)
    {
        List<LikeServiceComment> list = likeServiceCommentService.selectLikeServiceCommentList(likeServiceComment);
        ExcelUtil<LikeServiceComment> util = new ExcelUtil<LikeServiceComment>(LikeServiceComment.class);
        util.exportExcel(response, list, "评论点赞数据");
    }

    /**
     * 获取评论点赞详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:likeServiceComment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(likeServiceCommentService.selectLikeServiceCommentById(id));
    }

    /**
     * 新增评论点赞
     */
    @PreAuthorize("@ss.hasPermi('manager:likeServiceComment:add')")
    @Log(title = "评论点赞", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LikeServiceComment likeServiceComment)
    {
        return toAjax(likeServiceCommentService.insertLikeServiceComment(likeServiceComment));
    }

    /**
     * 修改评论点赞
     */
    @PreAuthorize("@ss.hasPermi('manager:likeServiceComment:edit')")
    @Log(title = "评论点赞", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody LikeServiceComment likeServiceComment)
    {
        return toAjax(likeServiceCommentService.updateLikeServiceComment(likeServiceComment));
    }

    /**
     * 删除评论点赞
     */
    @PreAuthorize("@ss.hasPermi('manager:likeServiceComment:remove')")
    @Log(title = "评论点赞", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(likeServiceCommentService.deleteLikeServiceCommentByIds(ids));
    }
}
