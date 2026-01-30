package com.algoshare.services;

import com.algoshare.model.User;
import com.algoshare.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
//BCryptoPasswordEncoder provides password hashing functionality(password safety)
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service //Marks this as service/business logic component

public class UserServices {

    @Autowired
    private UserRepository userRepository;

    //BCrypt -> standard industry encryption for passwords
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    //SIGNUP logic 
    public User signup(User user) {

        //Encrypt the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user); //Insert into database
    }

    //LOGIN logic
    public Optional<User> login(String email, String password) {
        //First check if user exists by email
        Optional<User> userOpt = userRepository.findByEmail(email);

        if(userOpt.isPresent()){
            User user = userOpt.get();

            if(passwordEncoder.matches(password, user.getPassword())) {
                return Optional.of(user);
            }
        } 
        return Optional.empty(); //Login failed
    }
}
 
