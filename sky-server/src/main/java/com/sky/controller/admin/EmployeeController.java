package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
//@Tag(name = "员工管理")
@Api(tags = "员工相关接口")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
//    @Operation(summary = "员工登录")
    @ApiOperation(value = "员工登录")
    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@ApiParam(name = "员工登录信息") @RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }


    /**
     * 新增
     * @return
     */
    @ApiOperation(value = "新增员工")
    @PostMapping()
    public Result<EmployeeDTO> addEmp (@ApiParam(name = "新增员工信息") @RequestBody EmployeeDTO employeeDTO) {
        this.employeeService.addEmp(employeeDTO);
        return Result.success();
    }
    /**
     * 员工分页查询
     * @return
     */
    @ApiOperation(value = "员工分页查询")
    @GetMapping("/page")
    public Result<PageResult> getEmpPageData(@ApiParam(name = "分页查询参数") EmployeePageQueryDTO query) {
        PageResult pageResult = this.employeeService.queryPage(query);
        return Result.success(pageResult);
    }

    /**
     * 启用禁用员工账号
     * @return
     */
    @ApiOperation(value = "启用、禁用员工")
    @PostMapping("/status/{status}")
    public Result<Void> empStatusChangeHandler(
            @Parameter(description = "员工状态：1启用，0禁用",required = true)
            @PathVariable("status") Integer status,
            @Parameter(description = "员工ID", required = true)
            @RequestParam("id") Long id) {

        System.out.println("修改员工status，" + status + "----" + id);
        this.employeeService.empStatusChange(status, id);
        return Result.success();
    }


    /*
    *   根据ID查询员工
    *
    *   @return Employee
    * */
    @ApiOperation(value = "根据ID查询员工信息")
    @GetMapping("/{id}")
    public Result<Employee> getEmpDataById(@Parameter(description = "员工ID") @PathVariable("id") Integer id) {
        Employee empData = this.employeeService.getEmpById(id);
        return Result.success(empData);
    }

    /*
    *   修改员工信息
    *   @return void
    * */
    @ApiOperation(value = "修改员工信息")
    @PutMapping()
    public Result<Void> modifyEmp (@RequestBody EmployeeDTO empInfo) {
        this.employeeService.updateEmp(empInfo);
        return Result.success();
    }

    /**
     * 退出
     *
     * @return
     */
    @ApiOperation(value = "退出登录")
    @PostMapping("/logout")
    public Result<String> logout() {
        return Result.success();
    }

}
