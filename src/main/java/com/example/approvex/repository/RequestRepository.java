package com.example.approvex.repository;

import com.example.approvex.model.Request;
import com.example.approvex.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Integer> {

    List<Request> findByStudent(User student);

    List<Request> findByStatus(String status);

    @Query("SELECT r FROM Request r WHERE r.student.department = :department AND r.status = :status")
    List<Request> findByStudentDepartmentAndStatus(String department, String status);

}
