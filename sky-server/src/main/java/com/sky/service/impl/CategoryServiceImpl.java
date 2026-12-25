package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.mapper.CategoryMapper;
import com.sky.result.PageResult;
import com.sky.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public PageResult categoryPageData(CategoryPageQueryDTO query) {
        PageHelper.startPage(query.getPage(), query.getPageSize());
        Page<Category> pageRes = this.categoryMapper.categoryDataList(query);
        List<Category> result = pageRes.getResult();
        System.out.println("result = " + result);
        long total = pageRes.getTotal();
        return new PageResult(total, result);
    }

    @Override
    public void addCategory(CategoryDTO category) {
        Category categoryData = new Category();
        BeanUtils.copyProperties(category, categoryData);
        categoryData.setStatus(1);
        this.categoryMapper.insertCategoryData(categoryData);
    }

    @Override
    public void changeCategoryStatus(Integer status, Long id) {
        Category categoryObj = Category.builder().id(id).status(status).build();
        this.categoryMapper.updateCategoryData(categoryObj);
    }

    @Override
    public void modifyCategoryData(CategoryDTO categoryInfo) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryInfo, category);
        this.categoryMapper.updateCategoryData(category);
    }
}
