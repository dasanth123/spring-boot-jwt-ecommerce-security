package com.example.demo.service;

import com.example.demo.dto.RequestDto.UserDTO;
import com.example.demo.entity.User;
import com.example.demo.enums.Role;
import com.example.demo.exception.AlreadyExistException;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl  implements  UserService{
    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @Override
    public void register(UserDTO dto){
        boolean isExists=repo.existsByUsername(dto.getUsername());
        if (isExists) {
            throw new AlreadyExistException("Username Already Exists");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(encoder.encode(dto.getPassword()));
        user.setRole(Role.USER);
        repo.save(user);
    }
}
