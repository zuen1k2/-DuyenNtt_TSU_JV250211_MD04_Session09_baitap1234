package com.example.session09_hibernate.service;

import com.example.session09_hibernate.model.Category;


import java.util.List;


public interface CategoryService {
    List<Category> findAll();
    Category findById(int catalogId);

}
