package com.example.session09_hibernate.service.imp;

import com.example.session09_hibernate.model.Category;
import com.example.session09_hibernate.repository.CategoryRepository;
import com.example.session09_hibernate.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImp implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
    @Override
    public Category findById(int catalogId) {
        return categoryRepository.findById(catalogId);
    }


}
