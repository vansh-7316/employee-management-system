package com.example.employeemanagementsystem.service;


import com.example.employeemanagementsystem.dto.*;
import com.example.employeemanagementsystem.entity.User;
import com.example.employeemanagementsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;



    @Override
    public AuthResponse register(RegisterRequest request){


        User user = new User();

        user.setUsername(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole("USER");


        userRepository.save(user);


        String token = jwtService.generateToken(user);


        return new AuthResponse(token);

    }




    @Override
    public AuthResponse login(LoginRequest request){


        authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )

        );


        User user =
                userRepository.findByUsername(request.getUsername())
                        .orElseThrow();


        String token = jwtService.generateToken(user);


        return new AuthResponse(token);

    }

}