package com.example.approvex.repository;

import com.example.approvex.model.ApprovalHistory;
import com.example.approvex.model.Request;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApprovalHistoryRepository extends JpaRepository<ApprovalHistory, Integer> {

    List<ApprovalHistory> findByRequestOrderByTimestampAsc(Request request);

}
