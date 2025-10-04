package com.neteasy.manager.controller;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import com.neteasy.common.annotation.Anonymous;
import com.neteasy.common.utils.SecurityUtils;
import com.neteasy.manager.domain.vo.CommentVO;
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
import com.neteasy.manager.domain.ServiceComment;
import com.neteasy.manager.service.IServiceCommentService;
import com.neteasy.common.utils.poi.ExcelUtil;
import com.neteasy.common.core.page.TableDataInfo;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 通用评论Controller
 * 
 * @author zyuge
 * @date 2025-10-03
 */
@RestController
@RequestMapping("/manager/serviceComment")
public class ServiceCommentController extends BaseController
{
    @Autowired
    private IServiceCommentService serviceCommentService;

    // ==================== 前台接口 ====================

    /**
     * 前台-获取评论列表
     */
    @Anonymous
    @GetMapping("/front/list")
    public TableDataInfo frontList(@RequestParam Long postId, 
                                    @RequestParam String postType,
                                    @RequestParam(required = false, defaultValue = "1") Integer pageNum,
                                    @RequestParam(required = false, defaultValue = "10") Integer pageSize)
    {
        // 获取当前用户ID（可能为null，未登录用户）
        Long userId = null;
        try {
            userId = SecurityUtils.getUserId();
        } catch (Exception e) {
            // 未登录用户，userId保持为null
        }

        startPage();
        List<CommentVO> list = serviceCommentService.selectFrontCommentList(postId, postType, userId);
        return getDataTable(list);
    }

    /**
     * 前台-发布评论
     */
    @PostMapping("/front/add")
    @Log(title = "发布评论", businessType = BusinessType.INSERT)
    public AjaxResult frontAdd(@RequestBody ServiceComment serviceComment)
    {
        Long userId = getUserId();
        ServiceComment result = serviceCommentService.addFrontComment(serviceComment, userId);
        return AjaxResult.success("评论发布成功", result);
    }

    /**
     * 前台-删除评论
     */
    @DeleteMapping("/front/{commentId}")
    @Log(title = "删除评论", businessType = BusinessType.DELETE)
    public AjaxResult frontDelete(@PathVariable Long commentId)
    {
        Long userId = getUserId();
        serviceCommentService.deleteFrontComment(commentId, userId);
        return success("删除成功");
    }

    /**
     * 点赞评论
     */
    @PostMapping("/like/{commentId}")
    @Log(title = "点赞评论", businessType = BusinessType.OTHER)
    public AjaxResult like(@PathVariable Long commentId)
    {
        Long userId = getUserId();
        Map<String, Object> result = serviceCommentService.likeComment(commentId, userId);
        return AjaxResult.success("点赞成功", result);
    }

    /**
     * 取消点赞评论
     */
    @DeleteMapping("/unlike/{commentId}")
    @Log(title = "取消点赞评论", businessType = BusinessType.OTHER)
    public AjaxResult unlike(@PathVariable Long commentId)
    {
        Long userId = getUserId();
        Map<String, Object> result = serviceCommentService.unlikeComment(commentId, userId);
        return AjaxResult.success("取消点赞成功", result);
    }

    /**
     * 举报评论
     */
    @PostMapping("/report/{commentId}")
    @Log(title = "举报评论", businessType = BusinessType.OTHER)
    public AjaxResult report(@PathVariable Long commentId, 
                            @RequestBody Map<String, String> params)
    {
        Long userId = getUserId();
        String reason = params.get("reason");
        String description = params.get("description");
        serviceCommentService.reportComment(commentId, userId, reason, description);
        return success("举报成功，我们会尽快处理");
    }

    // ==================== 后台管理接口 ====================

    /**
     * 查询通用评论列表
     */
    @PreAuthorize("@ss.hasPermi('manager:serviceComment:list')")
    @GetMapping("/list")
    public TableDataInfo list(ServiceComment serviceComment)
    {
        startPage();
        List<ServiceComment> list = serviceCommentService.selectServiceCommentList(serviceComment);
        return getDataTable(list);
    }

    /**
     * 导出通用评论列表
     */
    @PreAuthorize("@ss.hasPermi('manager:serviceComment:export')")
    @Log(title = "通用评论", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ServiceComment serviceComment)
    {
        List<ServiceComment> list = serviceCommentService.selectServiceCommentList(serviceComment);
        ExcelUtil<ServiceComment> util = new ExcelUtil<ServiceComment>(ServiceComment.class);
        util.exportExcel(response, list, "通用评论数据");
    }

    /**
     * 获取通用评论详细信息
     */
    @PreAuthorize("@ss.hasPermi('manager:serviceComment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(serviceCommentService.selectServiceCommentById(id));
    }

    /**
     * 新增通用评论
     */
    @PreAuthorize("@ss.hasPermi('manager:serviceComment:add')")
    @Log(title = "通用评论", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ServiceComment serviceComment)
    {
        return toAjax(serviceCommentService.insertServiceComment(serviceComment));
    }

    /**
     * 修改通用评论
     */
    @PreAuthorize("@ss.hasPermi('manager:serviceComment:edit')")
    @Log(title = "通用评论", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ServiceComment serviceComment)
    {
        return toAjax(serviceCommentService.updateServiceComment(serviceComment));
    }

    /**
     * 删除通用评论
     */
    @PreAuthorize("@ss.hasPermi('manager:serviceComment:remove')")
    @Log(title = "通用评论", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(serviceCommentService.deleteServiceCommentByIds(ids));
    }
}
