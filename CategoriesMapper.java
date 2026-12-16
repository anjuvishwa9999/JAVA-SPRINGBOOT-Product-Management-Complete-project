package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.categoriesDto;
import com.example.productmanagement.entity.Categories;

public class CategoriesMapper {

    public static categoriesDto mapToCategoriesDto(Categories categories){
        categoriesDto categoriesDto = new categoriesDto();
        categoriesDto.setCategoriesId(categories.getCategoriesId());
        categoriesDto.setCategoriesName(categories.getCategoriesName());
        return categoriesDto;
        
    }

    public static Categories mapToCategories(categoriesDto categoriesDto){
        Categories categories = new Categories();
        categories.setCategoriesId(categoriesDto.getCategoriesId());
        categories.setCategoriesName(categoriesDto.getCategoriesName());
        return categories;
    }

}
