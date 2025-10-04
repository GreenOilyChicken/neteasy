package com.neteasy.manager.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.neteasy.common.annotation.Excel;
import com.neteasy.common.core.domain.BaseEntity;

import javax.validation.constraints.*;

/**
 * 房屋租赁对象 housing_rental
 * 
 * @author zyuge
 * @date 2025-09-17
 */
@Data
public class HousingRental extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 标题 */
    @Excel(name = "标题")
    @NotBlank(message = "标题不能为空")
    private String title;

    @Excel(name = "所在城市")
    @NotBlank(message = "所在城市不能为空")
    private String city;

    /** 所在suburb */
    @Excel(name = "所在suburb")
    @NotBlank(message = "所在suburb不能为空")
    private String suburb;

    /** 地址 */
    @Excel(name = "地址")
    @NotBlank(message = "地址不能为空")
    private String address;

    /** 来源 */
    @Excel(name = "来源")
    @NotBlank(message = "来源不能为空")
    private String source;

    /** 房源是否在City */
    @Excel(name = "房源是否在City")
    private Integer isInCity;

    /** 类型 */
    @Excel(name = "类型")
    @NotBlank(message = "类型不能为空")
    private String propertyType;

    /** 室 */
    @Excel(name = "室")
    @NotNull(message = "室不能为空")
    private Long bedrooms;

    /** 卫 */
    @Excel(name = "卫")
    @NotNull(message = "卫不能为空")
    private Long bathrooms;

    /** 车库 */
    @Excel(name = "车库")
    @NotNull(message = "车库不能为空")
    private Long carport;

    /** 租金 */
    @Excel(name = "租金")
    @NotNull(message = "租金不能为空")
    private BigDecimal rent;

    /** 出租方式 */
    @Excel(name = "出租方式")
    @NotBlank(message = "出租方式不能为空")
    private String rentalType;

    /** 可入住时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "可入住时间", width = 30, dateFormat = "yyyy-MM-dd")
    @FutureOrPresent(message = "可入住时间不能早于今天")
    @NotNull(message = "可入住时间不能为空")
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
    @Pattern(message = "手机号格式不正确", regexp = "^(\\+?61|0)?4\\d{8}$")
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

    private Long minRent;
    private Long maxRent;

    private Integer status;
}
