package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface CategoryMapper {
    Page<Category> categoryDataList(CategoryPageQueryDTO query);

    @AutoFill(OperationType.INSERT)
    void insertCategoryData(Category category);

    @AutoFill(OperationType.UPDATE)
    void updateCategoryData(Category category);
}
