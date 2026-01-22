package com.LabWork.GateWayApp.Service;

import com.LabWork.GateWayApp.Entity.Roles;
import com.LabWork.GateWayApp.Entity.Users;
import com.LabWork.GateWayApp.Model.RegisterRequest;
import com.LabWork.GateWayApp.Repository.RolesRepository;
import com.LabWork.GateWayApp.Repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsersRepository userRepository;
    private final RolesRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AuthService(UsersRepository userRepository,
                       RolesRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public ResponseEntity<?> register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User already exists");
        }

        Roles role = roleRepository.findByName(request.getRole())
                .orElseGet(() -> {
                    Roles r = new Roles();
                    r.setName(request.getRole());
                    return roleRepository.save(r);
                });

        Users user = new Users();
        user.setEmail(request.getEmail());
        user.setUsername(request.getEmail().split("@")[0]);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);
        user.getRoles().add(role);

        userRepository.save(user);

        return ResponseEntity.ok("User Registered");
    }


}
