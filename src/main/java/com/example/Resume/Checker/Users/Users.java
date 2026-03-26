package com.example.Resume.Checker.Users;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private String phone;
    private String college;
    private String city;
    private String state;
    private String email;
    private String password;

    @ElementCollection
    private List<String> skills;

    @Lob
    private byte[] profilePicture;

    @Lob
    private byte[] resume;

    private String resumePath; // ✅ this will store uploaded file name

    public String getResumePath() {
        return resumePath;
    }

    public void setResumePath(String resumePath) {
        this.resumePath = resumePath;
    }
}
