package com.example.Resume.Checker.repository;

import com.example.Resume.Checker.Recruiter.Recruiters;
import com.example.Resume.Checker.Users.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecruiterRepository extends JpaRepository<Recruiters, Integer> {
    List<Recruiters> findByRoleContainingIgnoreCase(String role);

}
