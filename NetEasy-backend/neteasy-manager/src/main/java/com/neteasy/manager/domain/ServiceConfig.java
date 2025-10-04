package com.neteasy.manager.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.neteasy.common.annotation.Excel;
import com.neteasy.common.core.domain.BaseEntity;

/**
 * 房屋租赁配置对象 service_config
 * 
 * @author zyuge
 * @date 2025-09-18
 */
public class ServiceConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 别名 */
    @Excel(name = "别名")
    private String alias;

    /** label */
    @Excel(name = "label")
    private String dictLabel;

    /** value */
    @Excel(name = "value")
    private String dictValue;

    /** 类型 */
    @Excel(name = "类型")
    private Long type;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setAlias(String alias) 
    {
        this.alias = alias;
    }

    public String getAlias() 
    {
        return alias;
    }

    public void setDictLabel(String dictLabel) 
    {
        this.dictLabel = dictLabel;
    }

    public String getDictLabel() 
    {
        return dictLabel;
    }

    public void setDictValue(String dictValue) 
    {
        this.dictValue = dictValue;
    }

    public String getDictValue() 
    {
        return dictValue;
    }

    public void setType(Long type) 
    {
        this.type = type;
    }

    public Long getType() 
    {
        return type;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("alias", getAlias())
            .append("dictLabel", getDictLabel())
            .append("dictValue", getDictValue())
            .append("type", getType())
            .toString();
    }
}
