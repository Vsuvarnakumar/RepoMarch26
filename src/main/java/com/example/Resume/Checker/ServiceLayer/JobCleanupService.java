package com.example.Resume.Checker.ServiceLayer;

import com.example.Resume.Checker.Recruiter.Recruiters;
import com.example.Resume.Checker.repository.RecruiterRepository;

import jakarta.transaction.Transactional;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

// @Service
// public class JobCleanupService {

//     private final RecruiterRepository recruiterRepo;

//     public JobCleanupService(RecruiterRepository recruiterRepo) {
//         this.recruiterRepo = recruiterRepo;
//     }

//     @Transactional
//     @Scheduled(cron = "0 * * * * ?") // every minute
//     public void removeAllJobsForTest() {
//         List<Recruiters> jobs = recruiterRepo.findAll();
//         if (!jobs.isEmpty()) {
//             recruiterRepo.deleteAll(jobs);
//             System.out.println(jobs.size() + " jobs removed (test)");
//         } else {
//             System.out.println("No jobs to remove");
//         }
//     }
// }
@Service
public class JobCleanupService {

    private final RecruiterRepository recruiterRepo;

    public JobCleanupService(RecruiterRepository recruiterRepo) {
        this.recruiterRepo = recruiterRepo;
    }

    @Transactional
    @Scheduled(cron = "0 0 0 * * ?") // every day at midnight
    public void removeOldJobs() {
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);

        List<Recruiters> oldJobs = recruiterRepo.findAll().stream()
                .filter(job -> job.getCreatedAt() != null && job.getCreatedAt().isBefore(sevenDaysAgo))
                .toList();

        if (!oldJobs.isEmpty()) {
            recruiterRepo.deleteAll(oldJobs);
            System.out.println(oldJobs.size() + " old jobs removed.");
        } else {
            System.out.println("No old jobs to remove.");
        }
    }
}
