package com.neteasy.manager.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 回复视图对象
 * 
 * @author zyuge
 * @date 2025-10-03
 */
@Data
public class ReplyVO
{
    /** 回复ID */
    private Long id;

    /** 回复用户ID */
    private Long userId;

    /** 回复用户名 */
    private String userName;

    /** 用户头像URL */
    private String userAvatar;

    /** 被回复用户ID */
    private Long replyToUserId;

    /** 被回复用户名 */
    private String replyToUserName;

    /** 回复内容 */
    private String content;

    /** 点赞数 */
    private Integer likeCount;

    /** 当前用户是否已点赞 */
    private Boolean isLiked;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}

