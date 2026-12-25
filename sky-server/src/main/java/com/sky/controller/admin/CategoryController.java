package com.sky.controller.admin;


import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.dto.EmployeeDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/admin/category")
@Api(tags = "分类相关接口")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @ApiOperation(value = "分类分页查询")
    @GetMapping("/page")
    public Result getCategoryData(@ModelAttribute CategoryPageQueryDTO query) {
        PageResult pageResult = this.categoryService.categoryPageData(query);
        System.out.println("pageResult = " + pageResult);
        return Result.success(pageResult);
    }

    @ApiOperation(value = "添加分类")
    @PostMapping()
    public Result<Void> addCategory(@RequestBody CategoryDTO category){
        this.categoryService.addCategory(category);
        return Result.success();
    }

    @ApiOperation(value = "分类启用、禁用")
    @PostMapping("/status/{status}")
    public Result<Void> modifyCategoryStatus(@Parameter(name = "状态 1、启用 0、禁用") @PathVariable("status") Integer status, @Parameter(name = "员工ID") @RequestParam Long id) {
        this.categoryService.changeCategoryStatus(status, id);
        return Result.success();
    }

    @ApiOperation(value = "修改分类信息")
    @PutMapping()
    public Result<Void> modifyCategory(@RequestBody CategoryDTO categoryInfo) {
        this.categoryService.modifyCategoryData(categoryInfo);
        return Result.success();
    }
}
