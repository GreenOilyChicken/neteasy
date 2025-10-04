package com.neteasy.manager.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neteasy.common.annotation.Excel;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class HousingRentalDetailVo {
    /** 主键 */
    private Long id;

    /** 标题 */
    @Excel(name = "标题")
    private String title;

    @Excel(name = "所在城市")
    private String city;

    /** 所在suburb */
    @Excel(name = "所在suburb")
    private String suburb;

    /** 地址 */
    @Excel(name = "地址")
    private String address;

    /** 来源 */
    @Excel(name = "来源")
    private String source;

    /** 房源是否在City */
    @Excel(name = "房源是否在City")
    private Integer isInCity;

    /** 类型 */
    @Excel(name = "类型")
    private String propertyType;

    /** 室 */
    @Excel(name = "室")
    private Long bedrooms;

    /** 卫 */
    @Excel(name = "卫")
    private Long bathrooms;

    /** 车库 */
    @Excel(name = "车库")
    private Long carport;

    /** 租金 */
    @Excel(name = "租金")
    private BigDecimal rent;

    /** 出租方式 */
    @Excel(name = "出租方式")
    private String rentalType;

    /** 可入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "可入住时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date availableDate;

    /** 性别要求 */
    @Excel(name = "性别要求")
    private String genderRequirement;

    /** 是否能养宠物 */
    @Excel(name = "是否能养宠物")
    private String petPolicy;

    /** 配套设施 */
    @Excel(name = "配套设施")
    private String supportingFacility;

    /** 周边设施 */
    @Excel(name = "周边设施")
    private String surroundingFacility;

    /** 详细信息 */
    @Excel(name = "详细信息")
    private String detailedInfo;

    /** 轮播图 */
    @Excel(name = "轮播图")
    private String banner;

    /** 联系人 */
    @Excel(name = "联系人")
    @NotBlank(message = "联系人不能为空")
    private String contactPerson;

    /** 联系电话 */
    @Excel(name = "联系电话")
    @NotBlank(message = "联系电话不能为空")
    private String phoneNumber;

    /** 微信 */
    @Excel(name = "微信")
    private String wechat;

    /** QQ */
    @Excel(name = "QQ")
    private String qq;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String email;

    /** 浏览量 */
    @Excel(name = "浏览量")
    private Long viewCount;

    /** 评论量 */
    @Excel(name = "评论量")
    private Long commentCount;


    /** 创建者 */
    private String createByName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date registerTime;

    private String userAvatar;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;
}
