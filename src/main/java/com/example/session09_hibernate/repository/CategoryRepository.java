package com.example.session09_hibernate.repository;

import com.example.session09_hibernate.model.Category;


import java.util.List;

public interface CategoryRepository {
    List<Category> findAll();
    Category findById(int catalogId);
// boolean save(Category category);
//    boolean deleteById(int catalogId);
//    boolean update(Category category);

}
