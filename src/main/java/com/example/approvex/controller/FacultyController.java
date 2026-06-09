package com.example.approvex.controller;

import com.example.approvex.model.Request;
import com.example.approvex.model.User;
import com.example.approvex.service.RequestService;
import com.example.approvex.service.UserService;
import com.example.approvex.service.ApprovalHistoryService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;

@Controller
@RequestMapping("/faculty")
public class FacultyController {

    private final RequestService requestService;
    private final UserService userService;
    private final ApprovalHistoryService approvalHistoryService;

    public FacultyController(RequestService requestService, UserService userService, ApprovalHistoryService approvalHistoryService) {
        this.requestService = requestService;
        this.userService = userService;
        this.approvalHistoryService = approvalHistoryService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User faculty = userService.findByUsername(username).orElse(null);
        if (faculty != null) {
            model.addAttribute("requests", requestService.getRequestsByDepartmentAndStatus(faculty.getDepartment(), "PENDING"));
            model.addAttribute("user", faculty);
        } else {
            model.addAttribute("requests", new ArrayList<Request>());
        }
        return "faculty-dashboard";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable int id, @RequestParam String remark) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User faculty = userService.findByUsername(username).orElse(null);
        Request request = requestService.findById(id).orElse(null);
        if (request != null && faculty != null) {
            if ("Leave Request".equals(request.getRequestType())) {
                request.setStatus("APPROVED");
            } else {
                request.setStatus("FACULTY_APPROVED");
            }
            request.setFacultyRemark(remark);
            requestService.save(request);
            approvalHistoryService.logAction(request, faculty, request.getStatus(), remark);
        }
        return "redirect:/faculty/dashboard";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable int id, @RequestParam String remark) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User faculty = userService.findByUsername(username).orElse(null);
        Request request = requestService.findById(id).orElse(null);
        if (request != null && faculty != null) {
            request.setStatus("REJECTED");
            request.setFacultyRemark(remark);
            requestService.save(request);
            approvalHistoryService.logAction(request, faculty, "REJECTED", remark);
        }
        return "redirect:/faculty/dashboard";
    }

}
