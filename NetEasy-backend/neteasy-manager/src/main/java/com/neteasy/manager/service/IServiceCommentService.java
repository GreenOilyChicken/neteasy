package com.neteasy.manager.service;

import java.util.List;
import java.util.Map;
import com.neteasy.manager.domain.ServiceComment;
import com.neteasy.manager.domain.vo.CommentVO;

/**
 * 通用评论Service接口
 * 
 * @author zyuge
 * @date 2025-10-03
 */
public interface IServiceCommentService 
{
    /**
     * 查询通用评论
     * 
     * @param id 通用评论主键
     * @return 通用评论
     */
    public ServiceComment selectServiceCommentById(Long id);

    /**
     * 查询通用评论列表
     * 
     * @param serviceComment 通用评论
     * @return 通用评论集合
     */
    public List<ServiceComment> selectServiceCommentList(ServiceComment serviceComment);

    /**
     * 新增通用评论
     * 
     * @param serviceComment 通用评论
     * @return 结果
     */
    public int insertServiceComment(ServiceComment serviceComment);

    /**
     * 修改通用评论
     * 
     * @param serviceComment 通用评论
     * @return 结果
     */
    public int updateServiceComment(ServiceComment serviceComment);

    /**
     * 批量删除通用评论
     * 
     * @param ids 需要删除的通用评论主键集合
     * @return 结果
     */
    public int deleteServiceCommentByIds(Long[] ids);

    /**
     * 删除通用评论信息
     * 
     * @param id 通用评论主键
     * @return 结果
     */
    public int deleteServiceCommentById(Long id);

    /**
     * 查询前台评论列表
     * 
     * @param postId 帖子ID
     * @param postType 帖子类型
     * @param userId 当前用户ID（可为null）
     * @return 评论列表
     */
    public List<CommentVO> selectFrontCommentList(Long postId, String postType, Long userId);

    /**
     * 前台发布评论
     * 
     * @param serviceComment 评论信息
     * @param userId 当前用户ID
     * @return 结果
     */
    public ServiceComment addFrontComment(ServiceComment serviceComment, Long userId);

    /**
     * 前台删除评论
     * 
     * @param commentId 评论ID
     * @param userId 当前用户ID
     * @return 结果
     */
    public int deleteFrontComment(Long commentId, Long userId);

    /**
     * 点赞评论
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @return 点赞后的点赞数
     */
    public Map<String, Object> likeComment(Long commentId, Long userId);

    /**
     * 取消点赞评论
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @return 取消后的点赞数
     */
    public Map<String, Object> unlikeComment(Long commentId, Long userId);

    /**
     * 举报评论
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @param reason 举报原因
     * @param description 详细描述
     * @return 结果
     */
    public int reportComment(Long commentId, Long userId, String reason, String description);
}
