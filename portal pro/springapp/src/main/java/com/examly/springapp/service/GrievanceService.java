package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Grievance;

public interface GrievanceService {

    Grievance addGrievance(Grievance grievance);

    List<Grievance> getAllGrievances();

    Grievance getGrievanceById(int id);

    Grievance updateGrievance(int id, Grievance grievance);

    void deleteGrievance(int id);
}
