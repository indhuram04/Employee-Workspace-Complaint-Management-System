package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService; 

    @PostMapping
    public ResponseEntity<?> addGrievance(@RequestBody(required = false) Grievance grievance) {

        if (grievance == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(
                grievanceService.addGrievance(grievance),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<?> getAllGrievances() {
        List<Grievance> list = grievanceService.getAllGrievances();

        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable int id) {

        Grievance grievance = grievanceService.getGrievanceById(id);

        if (grievance == null) {
            return new ResponseEntity<>(
                    "Grievance not found with ID: " + id,
                    HttpStatus.NOT_FOUND
            );
        }

        return new ResponseEntity<>(grievance, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(
            @PathVariable int id,
            @RequestBody Grievance grievance) {

        return new ResponseEntity<>(
                grievanceService.updateGrievance(id, grievance),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrievance(@PathVariable int id) {
        grievanceService.deleteGrievance(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}




