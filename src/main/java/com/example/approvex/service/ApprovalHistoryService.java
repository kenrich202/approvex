package com.example.approvex.service;

import com.example.approvex.model.ApprovalHistory;
import com.example.approvex.model.Request;
import com.example.approvex.model.User;
import com.example.approvex.repository.ApprovalHistoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApprovalHistoryService {

    private final ApprovalHistoryRepository approvalHistoryRepository;

    public ApprovalHistoryService(ApprovalHistoryRepository approvalHistoryRepository) {
        this.approvalHistoryRepository = approvalHistoryRepository;
    }

    public void logAction(Request request, User actor, String action, String remark) {
        ApprovalHistory history = new ApprovalHistory();
        history.setRequest(request);
        history.setActor(actor);
        history.setAction(action);
        history.setRemark(remark);
        history.setTimestamp(LocalDateTime.now());
        approvalHistoryRepository.save(history);
    }

    public List<ApprovalHistory> getHistoryByRequest(Request request) {
        return approvalHistoryRepository.findByRequestOrderByTimestampAsc(request);
    }

}
