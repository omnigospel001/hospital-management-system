package com.hospital.management.system.servicesimpl;

import com.hospital.management.system.configs.ApplicationConfig;
import com.hospital.management.system.enums.RoleName;
import com.hospital.management.system.exceptions.InvalidPasswordException;
import com.hospital.management.system.models.Role;
import com.hospital.management.system.models.User;
import com.hospital.management.system.repostories.RoleRepository;
import com.hospital.management.system.repostories.UserRepository;
import com.hospital.management.system.requests.LoginRequest;
import com.hospital.management.system.requests.RegisterRequest;
import com.hospital.management.system.responses.LoginResponse;
import com.hospital.management.system.services.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;


@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager,
                           JwtService jwtService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    @Transactional
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow();

        boolean matches = passwordEncoder.matches(request.getPassword(), user.getPassword());

        if (!matches){
            System.out.println("Password does not match");
            throw new InvalidPasswordException("Bad Credentials, Try again");
        }

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        String token = jwtService.generateToken(user);
        return LoginResponse.builder().token(token).build();
    }

    @Override
    @Transactional
    public void register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already taken");
        }

        Role userRole = roleRepository.findByName(RoleName.ROLE_PATIENT).
                orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_PATIENT)
                        .build()));

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Collections.singleton(userRole))
                .build();
        userRepository.save(user);
    }
}

