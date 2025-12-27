package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.GrievanceCategory;

public interface GrievanceCategoryService {

    GrievanceCategory addCategory(GrievanceCategory category);

    List<GrievanceCategory> getAllCategories();

    GrievanceCategory getCategoryById(int id);

    GrievanceCategory updateCategory(int id, GrievanceCategory category);

    List<GrievanceCategory> searchCategories(String keyword);
}
