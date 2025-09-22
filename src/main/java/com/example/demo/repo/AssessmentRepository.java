package com.example.demo.repo;

import com.example.demo.domain.Assessment;
import com.example.demo.domain.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AssessmentRepository extends JpaRepository<Assessment, UUID> {
    List<Assessment> findByUserOrderByCreatedAtDesc(UserAccount user);
}