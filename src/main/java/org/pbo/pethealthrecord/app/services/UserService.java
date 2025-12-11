package org.pbo.pethealthrecord.app.services;

import org.pbo.pethealthrecord.app.dto.LoginForm;
import org.pbo.pethealthrecord.app.dto.RegisterForm;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired private UserRepository userRepo;

    public User register(RegisterForm form) {
        User user = new User();
        user.setName(form.getName());
        user.setEmail(form.getEmail());
        user.setPassword(form.getPassword()); // (Harusnya di-hash, tapi utk tugas ini plain text ok)
        return userRepo.save(user);
    }

    public User login(LoginForm form) {
        // Cari by email, lalu cek password
        return userRepo.findByEmail(form.getEmail())
                .filter(u -> u.getPassword().equals(form.getPassword()))
                .orElse(null);
    }
}