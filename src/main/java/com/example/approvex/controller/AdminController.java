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

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final RequestService requestService;
    private final UserService userService;
    private final ApprovalHistoryService approvalHistoryService;

    public AdminController(RequestService requestService, UserService userService, ApprovalHistoryService approvalHistoryService) {
        this.requestService = requestService;
        this.userService = userService;
        this.approvalHistoryService = approvalHistoryService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Request> all = requestService.getAllRequests();

        long totalCount = all.size();
        long approvedCount = all.stream()
                .filter(r -> "APPROVED".equals(r.getStatus())).count();
        long pendingCount = all.stream()
                .filter(r -> "PENDING".equals(r.getStatus())
                        || "FACULTY_APPROVED".equals(r.getStatus())
                        || "HOD_APPROVED".equals(r.getStatus())).count();
        long rejectedCount = all.stream()
                .filter(r -> "REJECTED".equals(r.getStatus())).count();

        model.addAttribute("requests", all);
        model.addAttribute("totalCount", totalCount);
        model.addAttribute("approvedCount", approvedCount);
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("rejectedCount", rejectedCount);

        return "admin-dashboard";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable int id, @RequestParam String remark) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User admin = userService.findByUsername(username).orElse(null);
        Request request = requestService.findById(id).orElse(null);
        if (request != null && admin != null) {
            request.setStatus("APPROVED");
            request.setAdminRemark(remark);
            requestService.save(request);
            approvalHistoryService.logAction(request, admin, "APPROVED", remark);
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable int id, @RequestParam String remark) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User admin = userService.findByUsername(username).orElse(null);
        Request request = requestService.findById(id).orElse(null);
        if (request != null && admin != null) {
            request.setStatus("REJECTED");
            request.setAdminRemark(remark);
            requestService.save(request);
            approvalHistoryService.logAction(request, admin, "REJECTED", remark);
        }
        return "redirect:/admin/dashboard";
    }

}
