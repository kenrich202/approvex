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
@RequestMapping("/hod")
public class HodController {

    private final RequestService requestService;
    private final UserService userService;
    private final ApprovalHistoryService approvalHistoryService;

    public HodController(RequestService requestService, UserService userService, ApprovalHistoryService approvalHistoryService) {
        this.requestService = requestService;
        this.userService = userService;
        this.approvalHistoryService = approvalHistoryService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User hod = userService.findByUsername(username).orElse(null);
        if (hod != null) {
            model.addAttribute("requests", requestService.getRequestsByDepartmentAndStatus(hod.getDepartment(), "FACULTY_APPROVED"));
            model.addAttribute("user", hod);
        } else {
            model.addAttribute("requests", new ArrayList<Request>());
        }
        return "hod-dashboard";
    }

    @PostMapping("/approve/{id}")
    public String approve(@PathVariable int id, @RequestParam String remark) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User hod = userService.findByUsername(username).orElse(null);
        Request request = requestService.findById(id).orElse(null);
        if (request != null && hod != null) {
            if ("Lab Access Permission".equals(request.getRequestType()) 
                    || "Certificate Request".equals(request.getRequestType())) {
                request.setStatus("APPROVED");
            } else {
                request.setStatus("HOD_APPROVED");
            }
            request.setHodRemark(remark);
            requestService.save(request);
            approvalHistoryService.logAction(request, hod, request.getStatus(), remark);
        }
        return "redirect:/hod/dashboard";
    }

    @PostMapping("/reject/{id}")
    public String reject(@PathVariable int id, @RequestParam String remark) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User hod = userService.findByUsername(username).orElse(null);
        Request request = requestService.findById(id).orElse(null);
        if (request != null && hod != null) {
            request.setStatus("REJECTED");
            request.setHodRemark(remark);
            requestService.save(request);
            approvalHistoryService.logAction(request, hod, "REJECTED", remark);
        }
        return "redirect:/hod/dashboard";
    }

}
