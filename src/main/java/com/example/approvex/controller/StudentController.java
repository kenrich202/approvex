package com.example.approvex.controller;

import com.example.approvex.model.Request;
import com.example.approvex.model.User;
import com.example.approvex.service.RequestService;
import com.example.approvex.service.UserService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final RequestService requestService;
    private final UserService userService;

    public StudentController(RequestService requestService, UserService userService) {
        this.requestService = requestService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.findByUsername(username).orElse(null);
        if (user == null) {
            return "redirect:/login";
        }
        List<Request> requests = requestService.getRequestsByStudent(user);

        long pendingCount = requests.stream()
                .filter(r -> "PENDING".equals(r.getStatus())
                        || "FACULTY_APPROVED".equals(r.getStatus())
                        || "HOD_APPROVED".equals(r.getStatus())).count();
        long approvedCount = requests.stream()
                .filter(r -> "APPROVED".equals(r.getStatus())).count();
        long rejectedCount = requests.stream()
                .filter(r -> "REJECTED".equals(r.getStatus())).count();

        model.addAttribute("user", user);
        model.addAttribute("requests", requests);
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("approvedCount", approvedCount);
        model.addAttribute("rejectedCount", rejectedCount);

        return "student-dashboard";
    }

    @GetMapping("/submit")
    public String submitForm(Model model) {
        model.addAttribute("request", new Request());
        return "student-submit";
    }

    @PostMapping("/submit")
    public String submitRequest(@ModelAttribute Request request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userService.findByUsername(username).orElse(null);
        if (user == null) {
            return "redirect:/login";
        }
        request.setStudent(user);
        requestService.submitRequest(request);
        return "redirect:/student/dashboard";
    }

}
