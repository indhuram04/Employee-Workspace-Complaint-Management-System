package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department department) {
        return new ResponseEntity<>(
                departmentService.addDepartment(department),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return new ResponseEntity<>(
                departmentService.getAllDepartments(),
                HttpStatus.OK
        );
    }


    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable int id) {
        return new ResponseEntity<>(
                departmentService.getDepartmentById(id),
                HttpStatus.OK
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable int id,
            @RequestBody Department department) {

        return new ResponseEntity<>(
                departmentService.updateDepartment(id, department),
                HttpStatus.OK
        );
    }

    @GetMapping("/page/{pageNo}/{pageSize}")
    public ResponseEntity<Page<Department>> paginateDepartments(
            @PathVariable int pageNo,
            @PathVariable int pageSize) {

        return new ResponseEntity<>(
                departmentService.getDepartmentsWithPagination(pageNo, pageSize),
                HttpStatus.OK
        );
    }
}

