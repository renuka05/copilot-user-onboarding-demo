package com.example.useronboarding.service;

import com.example.useronboarding.model.User;
import com.example.useronboarding.repository.UserRepository;
import com.example.useronboarding.workflow.ApprovalWorkflowProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ApprovalWorkflowProducer approvalWorkflowProducer;

    @Transactional
    public void approveUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setStatus(User.Status.APPROVED);
        userRepository.save(user);
        approvalWorkflowProducer.sendApprovalRequest(userId); // Notify workflow
    }

    @Transactional
    public void rejectUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setStatus(User.Status.REJECTED);
        userRepository.save(user);
        approvalWorkflowProducer.sendApprovalRequest(userId); // Notify workflow
    }
}