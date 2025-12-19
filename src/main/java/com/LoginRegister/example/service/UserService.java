package com.LoginRegister.example.service;


import com.LoginRegister.example.entity.Users;
import com.LoginRegister.example.repository.UsersRepo;
import com.LoginRegister.example.requests.LoginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UsersRepo usersRepo;

    public Users addUser(Users user){

        return usersRepo.save(user);
}


public Boolean LoginUser(LoginRequest loginRequest) {

        Optional<Users>Users user = usersRepo.findById(loginRequest.getUserId());
        if(user == null){
            return false;
        }
        Users user1 = user.g
    }
}
