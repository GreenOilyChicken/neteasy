package com.neteasy.manager.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.neteasy.common.annotation.Excel;
import com.neteasy.common.core.domain.BaseEntity;

/**
 * 通用评论对象 service_comment
 * 
 * @author zyuge
 * @date 2025-10-03
 */
public class ServiceComment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 所属帖子ID */
    @Excel(name = "所属帖子ID")
    private Long postId;

    /** 帖子类型 */
    @Excel(name = "帖子类型")
    private String postType;

    /** 父评论ID */
    @Excel(name = "父评论ID")
    private Long parentId;

    /** 评论用户ID */
    @Excel(name = "评论用户ID")
    private Long userId;

    /** 评论内容 */
    @Excel(name = "评论内容")
    private String content;

    /** 被@的用户ID列表 */
    @Excel(name = "被@的用户ID列表")
    private String mentionIds;

    /** 图片URL */
    @Excel(name = "图片URL")
    private String imageUrl;

    /** 状态：1=已上线，0=已下线/禁用 */
    @Excel(name = "状态：1=已上线，0=已下线/禁用")
    private Long status;

    /** 是否逻辑删除：1=已删除，0=正常 */
    @Excel(name = "是否逻辑删除：1=已删除，0=正常")
    private Long isDeleted;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setPostId(Long postId) 
    {
        this.postId = postId;
    }

    public Long getPostId() 
    {
        return postId;
    }

    public void setPostType(String postType) 
    {
        this.postType = postType;
    }

    public String getPostType() 
    {
        return postType;
    }

    public void setParentId(Long parentId) 
    {
        this.parentId = parentId;
    }

    public Long getParentId() 
    {
        return parentId;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setContent(String content) 
    {
        this.content = content;
    }

    public String getContent() 
    {
        return content;
    }

    public void setMentionIds(String mentionIds) 
    {
        this.mentionIds = mentionIds;
    }

    public String getMentionIds() 
    {
        return mentionIds;
    }

    public void setImageUrl(String imageUrl) 
    {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() 
    {
        return imageUrl;
    }

    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
    }

    public void setIsDeleted(Long isDeleted) 
    {
        this.isDeleted = isDeleted;
    }

    public Long getIsDeleted() 
    {
        return isDeleted;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("postId", getPostId())
            .append("postType", getPostType())
            .append("parentId", getParentId())
            .append("userId", getUserId())
            .append("content", getContent())
            .append("mentionIds", getMentionIds())
            .append("imageUrl", getImageUrl())
            .append("status", getStatus())
            .append("isDeleted", getIsDeleted())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
