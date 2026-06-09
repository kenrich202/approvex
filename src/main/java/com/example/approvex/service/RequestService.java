package com.example.approvex.service;

import com.example.approvex.model.Request;
import com.example.approvex.model.User;
import com.example.approvex.repository.RequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RequestService {

    private final RequestRepository requestRepository;

    public RequestService(RequestRepository requestRepository) {
        this.requestRepository = requestRepository;
    }

    public Request submitRequest(Request request) {
        return requestRepository.save(request);
    }

    public List<Request> getRequestsByStudent(User student) {
        return requestRepository.findByStudent(student);
    }

    public List<Request> getRequestsByStatus(String status) {
        return requestRepository.findByStatus(status);
    }

    public List<Request> getRequestsByDepartmentAndStatus(String department, String status) {
        return requestRepository.findByStudentDepartmentAndStatus(department, status);
    }

    public Optional<Request> findById(int id) {
        return requestRepository.findById(id);
    }

    public Request save(Request request) {
        return requestRepository.save(request);
    }

    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

}
