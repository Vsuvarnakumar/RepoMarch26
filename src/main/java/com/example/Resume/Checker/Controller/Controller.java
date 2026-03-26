package com.example.Resume.Checker.Controller;

import com.example.Resume.Checker.ServiceLayer.UserService;
import com.example.Resume.Checker.Users.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/profile")
@CrossOrigin(origins = "*")
public class Controller {
    @Autowired
    UserService userService ;
    @PostMapping
    public String addUser(@RequestBody Users user) {
        Users savedUser = userService.addUser(user); // use your method name
        if (savedUser == null) {
            return "Email already exists"; // duplicate → no row created
        }
        return "Account Created Successfully"; // success → row created
    }
    @GetMapping("/{id}")
    public Users getUserById(@PathVariable int id) {
        return userService.findUserById(id);
    }
    @GetMapping
    public List<Users> findAllUsers() {
        return userService.findAllUsers();
    }
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable int id) {
        userService.deleteUserById(id);
    }
    @PostMapping("/login")
    public String loginUser(@RequestBody Users user) {
        Users existingUser = userService.findByEmail(user.getEmail());
        if (existingUser == null) {
            return "User not found";
        }
        if (!existingUser.getPassword().equals(user.getPassword())) {
            return "Invalid password";
        }
        return "Login successful";
    }

    @GetMapping("/email/{email}")
    public Users getUserByEmail(@PathVariable String email) {
        Users existingUser = userService.findByEmail(email);
        if (existingUser == null) {
            throw new RuntimeException("User not found");
        }
        return existingUser;
    }
    @PutMapping("/update/{email}")
    public Users updateUser(@PathVariable String email, @RequestBody Users updatedUser) {
        Users existingUser = userService.findByEmail(email);
        if (existingUser == null) {
            throw new RuntimeException("User not found with email: " + email);
        }

        existingUser.setName(updatedUser.getName());
        existingUser.setPhone(updatedUser.getPhone());
        existingUser.setCollege(updatedUser.getCollege());
        existingUser.setCity(updatedUser.getCity());
        existingUser.setState(updatedUser.getState());
        existingUser.setSkills(updatedUser.getSkills());

        return userService.UpdateUser(existingUser);
    }
    @PostMapping("/uploadResume/{email}")
    public String uploadResume(@PathVariable String email, @RequestParam("resume") MultipartFile file) {
        try {
            userService.uploadResumeFile(email, file);
            return "Resume uploaded successfully!";
        } catch (Exception e) {
            return "Error uploading resume: " + e.getMessage();
        }
    }


}
