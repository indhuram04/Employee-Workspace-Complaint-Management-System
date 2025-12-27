package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService service;

    @PostMapping
    public ResponseEntity<GrievanceCategory> add(@RequestBody GrievanceCategory category) {
        return new ResponseEntity<>(service.addCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAll() {
        return new ResponseEntity<>(service.getAllCategories(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getById(@PathVariable int id) {
        return new ResponseEntity<>(service.getCategoryById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> update(
            @PathVariable int id,
            @RequestBody GrievanceCategory category) {

        return new ResponseEntity<>(service.updateCategory(id, category), HttpStatus.OK);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> search(@PathVariable String keyword) {
        return new ResponseEntity<>(service.searchCategories(keyword), HttpStatus.OK);
    }
}

