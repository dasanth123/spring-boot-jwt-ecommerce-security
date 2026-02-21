package com.example.demo.controller;

import com.example.demo.dto.RequestDto.UserDTO;
import com.example.demo.enums.RestApiStatusCodes;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.UserService;
import com.example.demo.utils.Endpointbundle;
import com.example.demo.utils.ResponseWrapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(Endpointbundle.AUTH)
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;
    private final JwtUtil util;

    @PostMapping(Endpointbundle.REGISTER)
    public ResponseEntity<ResponseWrapper<String>> register(@RequestBody UserDTO dto) {
        userService.register(dto);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(
                RestApiStatusCodes.SUCCESS.getCode(),
                "User Registered Successfully",
                null
        ));
    }

    @PostMapping(Endpointbundle.LOGIN)
    public ResponseEntity<ResponseWrapper<String>> login(@RequestBody UserDTO dto){
        manager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getUsername(),
                        dto.getPassword()
                )
        );
        String token= util.generateToken(dto.getUsername());
        return  ResponseEntity.status(HttpStatus.OK).body(new ResponseWrapper<>(RestApiStatusCodes.SUCCESS.getCode(),
                "Login Successfully",
                token));
    }
}
