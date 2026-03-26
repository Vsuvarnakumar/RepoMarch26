package com.example.Resume.Checker.Recruiter;

import com.example.Resume.Checker.Users.Users;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Recruiters {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @JsonProperty("company_name")
    private String companyName;

    private String role;
    private String city;
    private String state;

    @JsonProperty("company_website")
    private String companyWebsite;

    @JsonProperty("required_skills")
    @Column(length = 500)
    private String requiredSkills;

    @Lob
    private String description;

    @ManyToMany
    private List<Users> applicants = new ArrayList<>();

    private LocalDateTime createdAt;

    // Automatically set createdAt before persisting
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
