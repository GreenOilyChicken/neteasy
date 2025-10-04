package com.neteasy.manager.service.impl;

import java.util.List;
import com.neteasy.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.LikeServiceCommentMapper;
import com.neteasy.manager.domain.LikeServiceComment;
import com.neteasy.manager.service.ILikeServiceCommentService;

/**
 * 评论点赞Service业务层处理
 * 
 * @author zyuge
 * @date 2025-10-03
 */
@Service
public class LikeServiceCommentServiceImpl implements ILikeServiceCommentService 
{
    @Autowired
    private LikeServiceCommentMapper likeServiceCommentMapper;

    /**
     * 查询评论点赞
     * 
     * @param id 评论点赞主键
     * @return 评论点赞
     */
    @Override
    public LikeServiceComment selectLikeServiceCommentById(Long id)
    {
        return likeServiceCommentMapper.selectLikeServiceCommentById(id);
    }

    /**
     * 查询评论点赞列表
     * 
     * @param likeServiceComment 评论点赞
     * @return 评论点赞
     */
    @Override
    public List<LikeServiceComment> selectLikeServiceCommentList(LikeServiceComment likeServiceComment)
    {
        return likeServiceCommentMapper.selectLikeServiceCommentList(likeServiceComment);
    }

    /**
     * 新增评论点赞
     * 
     * @param likeServiceComment 评论点赞
     * @return 结果
     */
    @Override
    public int insertLikeServiceComment(LikeServiceComment likeServiceComment)
    {
        likeServiceComment.setCreateTime(DateUtils.getNowDate());
        return likeServiceCommentMapper.insertLikeServiceComment(likeServiceComment);
    }

    /**
     * 修改评论点赞
     * 
     * @param likeServiceComment 评论点赞
     * @return 结果
     */
    @Override
    public int updateLikeServiceComment(LikeServiceComment likeServiceComment)
    {
        return likeServiceCommentMapper.updateLikeServiceComment(likeServiceComment);
    }

    /**
     * 批量删除评论点赞
     * 
     * @param ids 需要删除的评论点赞主键
     * @return 结果
     */
    @Override
    public int deleteLikeServiceCommentByIds(Long[] ids)
    {
        return likeServiceCommentMapper.deleteLikeServiceCommentByIds(ids);
    }

    /**
     * 删除评论点赞信息
     * 
     * @param id 评论点赞主键
     * @return 结果
     */
    @Override
    public int deleteLikeServiceCommentById(Long id)
    {
        return likeServiceCommentMapper.deleteLikeServiceCommentById(id);
    }
}
