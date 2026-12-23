package com.sky.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@ApiModel(description = "新增员工信息")
@Data
public class EmployeeDTO implements Serializable {
    @ApiModelProperty("员工ID")
    private Long id;
    @ApiModelProperty("用户名")
    private String username;
    @ApiModelProperty("姓名")
    private String name;
    @ApiModelProperty("员工电话")
    private String phone;
    @ApiModelProperty("员工性别")
    private String sex;
    @ApiModelProperty("身份证号")
    private String idNumber;

}
