
package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository repository;

    @Override
    public GrievanceCategory addCategory(GrievanceCategory category) {
        return repository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(int id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public GrievanceCategory updateCategory(int id, GrievanceCategory category) {
        category.setCategoryId(id);
        return repository.save(category);
    }

    @Override
    public List<GrievanceCategory> searchCategories(String keyword) {
        return repository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}
