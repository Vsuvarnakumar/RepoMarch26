package com.example.Resume.Checker.ServiceLayer;

import com.example.Resume.Checker.Users.Users;
import com.example.Resume.Checker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepository repo;

    public Users addUser(Users user) {
        if (repo.findByEmail(user.getEmail()).isPresent()) {
            return null; // email exists → don’t create
        }
        return repo.save(user); // save only if email not exists
    }

    public Users UpdateUser(Users user) {
        return repo.save(user);
    }

    public Users findUserById(int id) {
        return repo.findById(id).orElse(null);
    }

    public List<Users> findAllUsers() {
        return repo.findAll();
    }

    public void deleteUserById(int id) {
        repo.deleteById(id);
    }

    public void updateResume(String email, MultipartFile file) throws IOException {
        Users user = repo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        user.setResume(file.getBytes());
        repo.save(user);
    }

    public Users findByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }

    public String uploadResumeFile(String email, MultipartFile file) throws IOException {
        Users user = repo.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));

        // Folder where resumes are saved
        String uploadDir = System.getProperty("user.dir") + "/resumes/";
        Files.createDirectories(Paths.get(uploadDir)); // ensure folder exists

        // Filename format: email_originalFilename
        String fileName = email + "_" + Paths.get(file.getOriginalFilename()).getFileName().toString();
        Path filePath = Paths.get(uploadDir + fileName);

        // Save file
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Optional: store filename in DB (if you have a resume field)
        user.setResumePath(fileName);
        repo.save(user);

        return "Resume uploaded successfully: " + fileName;
    }
}