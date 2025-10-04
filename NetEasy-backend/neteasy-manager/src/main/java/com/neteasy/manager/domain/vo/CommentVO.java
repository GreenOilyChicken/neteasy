package com.neteasy.manager.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 评论视图对象
 * 
 * @author zyuge
 * @date 2025-10-03
 */
@Data
public class CommentVO
{
    /** 评论ID */
    private Long id;

    /** 帖子ID */
    private Long postId;

    /** 帖子类型 */
    private String postType;

    /** 父评论ID */
    private Long parentId;

    /** 评论用户ID */
    private Long userId;

    /** 评论用户名 */
    private String userName;

    /** 用户头像URL */
    private String userAvatar;

    /** 评论内容 */
    private String content;

    /** 图片URL */
    private String imageUrl;

    /** 点赞数 */
    private Integer likeCount;

    /** 回复数 */
    private Integer replyCount;

    /** 当前用户是否已点赞 */
    private Boolean isLiked;

    /** 是否是帖子作者 */
    private Boolean isAuthor;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 回复列表 */
    private List<ReplyVO> replies;
}

