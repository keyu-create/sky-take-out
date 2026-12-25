package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.result.PageResult;


public interface CategoryService {
    PageResult categoryPageData (CategoryPageQueryDTO query);
    void addCategory(CategoryDTO category);
    void changeCategoryStatus(Integer status, Long id);
    void modifyCategoryData(CategoryDTO categoryInfo);
}
