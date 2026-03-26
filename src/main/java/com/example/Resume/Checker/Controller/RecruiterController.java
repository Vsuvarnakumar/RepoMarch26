package com.example.Resume.Checker.Controller;

import com.example.Resume.Checker.Recruiter.Recruiters;
import com.example.Resume.Checker.ServiceLayer.RecruiterService;
import com.example.Resume.Checker.Users.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Recruiter")
public class RecruiterController {

    @Autowired
    private RecruiterService rService;
    @GetMapping
    public List<Recruiters> findAllRecruiters()
    {
        return rService.findAllRecruiters();
    }
    @GetMapping("/{id}")
    public Recruiters findRecruiterById(@PathVariable int id)
    {
        return rService.findRecruiterById(id);
    }
    @PostMapping
    public Recruiters saveRecruiter(@RequestBody Recruiters r){
        return rService.addRecruiter(r); // now returns JSON
    }

    @DeleteMapping("/{id}")
    public void deleteRecruiters(@PathVariable int id)
    {
        rService.deleteRecruiter(id);
    }
    @PostMapping("/search")
    public List<Recruiters> searchRecruiters(@RequestBody Map<String, String> payload){
        String role = payload.get("role");
        return rService.findRecruitersByRole(role);
    }
    @PostMapping("/{id}/apply")
    public Map<String, String> applyToRecruiter(@PathVariable int id, @RequestBody Map<String,String> payload) {
        String email = payload.get("email");
        rService.applyUserToRecruiterByEmail(id, email);
        return Map.of("message", "Applied successfully!");
    }

}
