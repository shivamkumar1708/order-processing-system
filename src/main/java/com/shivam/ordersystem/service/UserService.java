package com.shivam.ordersystem.service;


import com.shivam.ordersystem.entity.User;
import com.shivam.ordersystem.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(String username,String password){
        Optional<User> user =userRepository.findByUserName(username);

        if(user !=null || !user.isEmpty()){
            throw new RuntimeException("User already exists with username "+username);
        }
            User savedUser = User.builder()
                    .username(username)
                    .role("ADMIN")
                    .password(password).build();
            userRepository.save(savedUser);


        return savedUser;
    }
}
