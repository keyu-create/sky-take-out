package com.sky.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@ApiModel(description = "员工查询分页参数")
@Data
public class EmployeePageQueryDTO implements Serializable {

    //员工姓名
    @ApiModelProperty("姓名")
    private String name;

    //页码
    @ApiModelProperty("页码")
    private int page;

    //每页显示记录数
    @ApiModelProperty("分页条数")
    private int pageSize;

}
