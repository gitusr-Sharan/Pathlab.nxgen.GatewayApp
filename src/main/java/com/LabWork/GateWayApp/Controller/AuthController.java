package com.LabWork.GateWayApp.Controller;

import com.LabWork.GateWayApp.Model.LoginRequest;
import com.LabWork.GateWayApp.Model.RegisterRequest;
import com.LabWork.GateWayApp.Repository.UsersRepository;
import com.LabWork.GateWayApp.Service.AuthService;
import com.LabWork.GateWayApp.Service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {

    private final AuthenticationManager authenticationManager;

    private final UsersRepository usersRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthService authService;

    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, UsersRepository usersRepository, PasswordEncoder passwordEncoder, AuthService authService, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.authService = authService;
        this.jwtService = jwtService;
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){

        System.out.println("EMAIL    = [" + request.getEmail() + "]");
        System.out.println("PASSWORD = [" + request.getPassword() + "]");
        System.out.println("PWD LEN  = " +
                (request.getPassword() == null ? "null" : request.getPassword().length())
        );

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        String token = jwtService.generateToken(auth.getName());

        return ResponseEntity.ok(Map.of(
                "message", "Login successful",
                "token", token,
                "role", auth.getAuthorities().iterator().next().getAuthority()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequest request){

        authService.register(request);
        return ResponseEntity.ok("User Registered Successfully");
    }
}
