package com.example.useronboarding.service;

import com.example.useronboarding.dto.RegistrationRequest;
import com.example.useronboarding.model.User;
import com.example.useronboarding.repository.UserRepository;
import com.example.useronboarding.workflow.ApprovalWorkflowProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ApprovalWorkflowProducer approvalWorkflowProducer;

    @Transactional
    public void registerUser(RegistrationRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setStatus(User.Status.PENDING);
        user.setCreatedAt(LocalDateTime.now());
        userRepository.save(user);
        approvalWorkflowProducer.sendApprovalRequest(user.getId());
    }
}
