package com.example.Resume.Checker.ServiceLayer;

import com.example.Resume.Checker.Recruiter.Recruiters;
import com.example.Resume.Checker.Users.Users;
import com.example.Resume.Checker.repository.RecruiterRepository;
import com.example.Resume.Checker.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecruiterService {
    @Autowired
    RecruiterRepository  recruiterRepo;

    public Recruiters addRecruiter(Recruiters rec){
        return recruiterRepo.save(rec); // return saved object
    }

    public List<Recruiters> findAllRecruiters(){
        return recruiterRepo.findAll();
    }
    public Recruiters findRecruiterById(int id){
        return recruiterRepo.findById(id).orElse(null);
    }
    public void deleteRecruiter(int id){
        recruiterRepo.deleteById(id);
    }
    public List<Recruiters> findRecruitersByRole(String role){
        return recruiterRepo.findByRoleContainingIgnoreCase(role);
    }
    @Autowired
    UserRepository userRepo;
    @Transactional
    public void applyUserToRecruiterByEmail(int recruiterId, String email) {
        Recruiters recruiter = recruiterRepo.findById(recruiterId).orElse(null);
        Users user = userRepo.findByEmail(email).orElse(null); // unwrap Optional
        if (recruiter != null && user != null) {
            recruiter.getApplicants().add(user);
            recruiterRepo.save(recruiter);
        }
    }


}
