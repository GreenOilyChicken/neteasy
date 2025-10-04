package com.neteasy.manager.domain.vo;

import com.neteasy.common.annotation.Excel;
import lombok.Data;

@Data
public class ServiceConfigVo {
    private String alias;
    private String dictLabel;
    private String dictValue;
}
