package com.neteasy.manager.service;

import java.util.List;
import com.neteasy.manager.domain.LikeServiceComment;

/**
 * 评论点赞Service接口
 * 
 * @author zyuge
 * @date 2025-10-03
 */
public interface ILikeServiceCommentService 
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
     * 批量删除评论点赞
     * 
     * @param ids 需要删除的评论点赞主键集合
     * @return 结果
     */
    public int deleteLikeServiceCommentByIds(Long[] ids);

    /**
     * 删除评论点赞信息
     * 
     * @param id 评论点赞主键
     * @return 结果
     */
    public int deleteLikeServiceCommentById(Long id);
}
