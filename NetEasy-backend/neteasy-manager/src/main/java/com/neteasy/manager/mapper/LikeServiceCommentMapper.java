package com.neteasy.manager.mapper;

import java.util.List;
import com.neteasy.manager.domain.LikeServiceComment;
import org.apache.ibatis.annotations.Param;

/**
 * 评论点赞Mapper接口
 * 
 * @author zyuge
 * @date 2025-10-03
 */
public interface LikeServiceCommentMapper 
{
    /**
     * 查询评论点赞
     * 
     * @param id 评论点赞主键
     * @return 评论点赞
     */
    public LikeServiceComment selectLikeServiceCommentById(Long id);

    /**
     * 查询评论点赞列表
     * 
     * @param likeServiceComment 评论点赞
     * @return 评论点赞集合
     */
    public List<LikeServiceComment> selectLikeServiceCommentList(LikeServiceComment likeServiceComment);

    /**
     * 新增评论点赞
     * 
     * @param likeServiceComment 评论点赞
     * @return 结果
     */
    public int insertLikeServiceComment(LikeServiceComment likeServiceComment);

    /**
     * 修改评论点赞
     * 
     * @param likeServiceComment 评论点赞
     * @return 结果
     */
    public int updateLikeServiceComment(LikeServiceComment likeServiceComment);

    /**
     * 删除评论点赞
     * 
     * @param id 评论点赞主键
     * @return 结果
     */
    public int deleteLikeServiceCommentById(Long id);

    /**
     * 批量删除评论点赞
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLikeServiceCommentByIds(Long[] ids);

    /**
     * 查询用户是否已点赞
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @return 点赞记录
     */
    public LikeServiceComment selectByCommentAndUser(@Param("commentId") Long commentId, @Param("userId") Long userId);

    /**
     * 删除点赞记录
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @return 结果
     */
    public int deleteByCommentAndUser(@Param("commentId") Long commentId, @Param("userId") Long userId);
}
