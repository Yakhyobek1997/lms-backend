package com.example.lms.service;
import com.example.lms.domain.User;
import com.example.lms.dto.AuthDtos;
import com.example.lms.repository.UserRepository;
import com.example.lms.security.JwtService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository users;
    private final JwtService jwt;
    private final PasswordEncoder encoder = new BCryptPasswordEncoder();
    public AuthService(UserRepository users, JwtService jwt){
        this.users = users; this.jwt = jwt;
    }
    @Transactional
    public void signup(AuthDtos.SignupRequest req){
        users.findByEmail(req.email).ifPresent(u -> {throw new RuntimeException("Email already registered");});
        User u = new User();
        u.setEmail(req.email);
        u.setPassword(encoder.encode(req.password));
        u.setFullName(req.fullName);
        u.setRoles("STUDENT");
        u.setStatus("ACTIVE");
        users.save(u);
    }
    public String login(AuthDtos.LoginRequest req){
        User u = users.findByEmail(req.email).orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if(!encoder.matches(req.password, u.getPassword())) throw new RuntimeException("Invalid credentials");
        return jwt.generateToken(u.getId(), u.getEmail(), u.roleSet());
    }
}
