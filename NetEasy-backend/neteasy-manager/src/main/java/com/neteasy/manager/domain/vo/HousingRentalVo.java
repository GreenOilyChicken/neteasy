package com.neteasy.manager.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.neteasy.common.annotation.Excel;
import lombok.Data;

import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class HousingRentalVo {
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

    /** 浏览量 */
    @Excel(name = "浏览量")
    private Long viewCount;

    /** 封面 */
    @Excel(name = "封面")
    private String cover;

    /** 创建者 */
    private String createByName;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
