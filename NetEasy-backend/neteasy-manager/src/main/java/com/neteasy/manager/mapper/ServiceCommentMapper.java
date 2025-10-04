package com.neteasy.manager.mapper;

import java.util.List;
import java.util.Map;
import com.neteasy.manager.domain.ServiceComment;
import com.neteasy.manager.domain.vo.CommentVO;
import org.apache.ibatis.annotations.Param;

/**
 * 通用评论Mapper接口
 * 
 * @author zyuge
 * @date 2025-10-03
 */
public interface ServiceCommentMapper 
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
     * 删除通用评论
     * 
     * @param id 通用评论主键
     * @return 结果
     */
    public int deleteServiceCommentById(Long id);

    /**
     * 批量删除通用评论
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteServiceCommentByIds(Long[] ids);

    /**
     * 查询前台评论列表（顶级评论）
     * 
     * @param postId 帖子ID
     * @param postType 帖子类型
     * @param userId 当前用户ID（可为null）
     * @return 评论列表
     */
    public List<CommentVO> selectFrontCommentList(@Param("postId") Long postId, 
                                                   @Param("postType") String postType, 
                                                   @Param("userId") Long userId);

    /**
     * 逻辑删除评论
     * 
     * @param id 评论ID
     * @return 结果
     */
    public int logicDeleteById(Long id);

    /**
     * 查询评论的点赞数
     * 
     * @param commentId 评论ID
     * @return 点赞数
     */
    public Integer selectLikeCount(Long commentId);

    /**
     * 查询评论的回复数
     * 
     * @param commentId 评论ID
     * @return 回复数
     */
    public Integer selectReplyCount(Long commentId);

    /**
     * 查询帖子的评论总数
     * 
     * @param postId 帖子ID
     * @param postType 帖子类型
     * @return 评论总数
     */
    public Integer selectCommentCountByPost(@Param("postId") Long postId, @Param("postType") String postType);
}
