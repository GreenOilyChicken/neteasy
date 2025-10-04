package com.neteasy.manager.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.neteasy.common.exception.ServiceException;
import com.neteasy.common.utils.DateUtils;
import com.neteasy.common.utils.StringUtils;
import com.neteasy.manager.domain.LikeServiceComment;
import com.neteasy.manager.domain.vo.CommentVO;
import com.neteasy.manager.mapper.LikeServiceCommentMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.neteasy.manager.mapper.ServiceCommentMapper;
import com.neteasy.manager.domain.ServiceComment;
import com.neteasy.manager.service.IServiceCommentService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 通用评论Service业务层处理
 * 
 * @author zyuge
 * @date 2025-10-03
 */
@Service
@Slf4j
public class ServiceCommentServiceImpl implements IServiceCommentService 
{
    @Autowired
    private ServiceCommentMapper serviceCommentMapper;

    @Autowired
    private LikeServiceCommentMapper likeServiceCommentMapper;

    /**
     * 查询通用评论
     * 
     * @param id 通用评论主键
     * @return 通用评论
     */
    @Override
    public ServiceComment selectServiceCommentById(Long id)
    {
        return serviceCommentMapper.selectServiceCommentById(id);
    }

    /**
     * 查询通用评论列表
     * 
     * @param serviceComment 通用评论
     * @return 通用评论
     */
    @Override
    public List<ServiceComment> selectServiceCommentList(ServiceComment serviceComment)
    {
        return serviceCommentMapper.selectServiceCommentList(serviceComment);
    }

    /**
     * 新增通用评论
     * 
     * @param serviceComment 通用评论
     * @return 结果
     */
    @Override
    public int insertServiceComment(ServiceComment serviceComment)
    {
        serviceComment.setCreateTime(DateUtils.getNowDate());
        return serviceCommentMapper.insertServiceComment(serviceComment);
    }

    /**
     * 修改通用评论
     * 
     * @param serviceComment 通用评论
     * @return 结果
     */
    @Override
    public int updateServiceComment(ServiceComment serviceComment)
    {
        serviceComment.setUpdateTime(DateUtils.getNowDate());
        return serviceCommentMapper.updateServiceComment(serviceComment);
    }

    /**
     * 批量删除通用评论
     * 
     * @param ids 需要删除的通用评论主键
     * @return 结果
     */
    @Override
    public int deleteServiceCommentByIds(Long[] ids)
    {
        return serviceCommentMapper.deleteServiceCommentByIds(ids);
    }

    /**
     * 删除通用评论信息
     * 
     * @param id 通用评论主键
     * @return 结果
     */
    @Override
    public int deleteServiceCommentById(Long id)
    {
        return serviceCommentMapper.deleteServiceCommentById(id);
    }

    /**
     * 查询前台评论列表
     * 
     * @param postId 帖子ID
     * @param postType 帖子类型
     * @param userId 当前用户ID（可为null）
     * @return 评论列表
     */
    @Override
    public List<CommentVO> selectFrontCommentList(Long postId, String postType, Long userId)
    {
        return serviceCommentMapper.selectFrontCommentList(postId, postType, userId);
    }

    /**
     * 前台发布评论
     * 
     * @param serviceComment 评论信息
     * @param userId 当前用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public ServiceComment addFrontComment(ServiceComment serviceComment, Long userId)
    {
        // 参数校验
        if (serviceComment.getPostId() == null || StringUtils.isEmpty(serviceComment.getPostType()))
        {
            throw new ServiceException("帖子ID和类型不能为空");
        }
        if (StringUtils.isEmpty(serviceComment.getContent()))
        {
            throw new ServiceException("评论内容不能为空");
        }
        if (serviceComment.getContent().length() > 500)
        {
            throw new ServiceException("评论内容不能超过500字");
        }

        serviceComment.setUserId(userId);
        serviceComment.setStatus(1L);
        serviceComment.setIsDeleted(0L);
        serviceComment.setCreateTime(new Date());
        serviceComment.setUpdateTime(new Date());

        serviceCommentMapper.insertServiceComment(serviceComment);

        return serviceComment;
    }

    /**
     * 前台删除评论
     * 
     * @param commentId 评论ID
     * @param userId 当前用户ID
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteFrontComment(Long commentId, Long userId)
    {
        ServiceComment comment = serviceCommentMapper.selectServiceCommentById(commentId);
        if (comment == null)
        {
            throw new ServiceException("评论不存在");
        }

        // 只能删除自己的评论
        if (!comment.getUserId().equals(userId))
        {
            throw new ServiceException("无权限删除该评论");
        }

        // 逻辑删除
        return serviceCommentMapper.logicDeleteById(commentId);
    }

    /**
     * 点赞评论
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @return 点赞后的点赞数
     */
    @Override
    @Transactional
    public Map<String, Object> likeComment(Long commentId, Long userId)
    {
        // 检查评论是否存在
        ServiceComment comment = serviceCommentMapper.selectServiceCommentById(commentId);
        if (comment == null)
        {
            throw new ServiceException("评论不存在");
        }

        // 检查是否已点赞
        LikeServiceComment existingLike = likeServiceCommentMapper.selectByCommentAndUser(commentId, userId);
        if (existingLike != null)
        {
            throw new ServiceException("已经点赞过了");
        }

        // 添加点赞记录
        LikeServiceComment like = new LikeServiceComment();
        like.setCommentId(commentId);
        like.setUserId(userId);
        like.setCreateTime(new Date());
        likeServiceCommentMapper.insertLikeServiceComment(like);

        // 获取最新点赞数
        Integer likeCount = serviceCommentMapper.selectLikeCount(commentId);

        Map<String, Object> result = new HashMap<>();
        result.put("likeCount", likeCount);
        return result;
    }

    /**
     * 取消点赞评论
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @return 取消后的点赞数
     */
    @Override
    @Transactional
    public Map<String, Object> unlikeComment(Long commentId, Long userId)
    {
        // 检查评论是否存在
        ServiceComment comment = serviceCommentMapper.selectServiceCommentById(commentId);
        if (comment == null)
        {
            throw new ServiceException("评论不存在");
        }

        // 检查是否已点赞
        LikeServiceComment existingLike = likeServiceCommentMapper.selectByCommentAndUser(commentId, userId);
        if (existingLike == null)
        {
            throw new ServiceException("还未点赞");
        }

        // 删除点赞记录
        likeServiceCommentMapper.deleteByCommentAndUser(commentId, userId);

        // 获取最新点赞数
        Integer likeCount = serviceCommentMapper.selectLikeCount(commentId);

        Map<String, Object> result = new HashMap<>();
        result.put("likeCount", likeCount);
        return result;
    }

    /**
     * 举报评论
     * 
     * @param commentId 评论ID
     * @param userId 用户ID
     * @param reason 举报原因
     * @param description 详细描述
     * @return 结果
     */
    @Override
    public int reportComment(Long commentId, Long userId, String reason, String description)
    {
        // 检查评论是否存在
        ServiceComment comment = serviceCommentMapper.selectServiceCommentById(commentId);
        if (comment == null)
        {
            throw new ServiceException("评论不存在");
        }

        if (StringUtils.isEmpty(reason))
        {
            throw new ServiceException("举报原因不能为空");
        }

        // TODO: 这里可以将举报信息保存到举报表中，供管理员审核
        // 暂时只记录日志
        log.warn("用户 {} 举报评论 {}, 原因: {}, 描述: {}", userId, commentId, reason, description);

        return 1;
    }
}
