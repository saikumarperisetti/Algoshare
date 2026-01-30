package com.algoshare.controller;

//Import user model (database object)
import com.algoshare.model.User;

//Import service layer that contains business logic
import com.algoshare.services.UserServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController //Marks this class as a REST API controller
@RequestMapping("api/users") //Every API here starts with /api/users


public class UserController {
    
    @Autowired
    private UserServices userServices;

    //----------------API 1:SIGNUP API ----------------
    @PostMapping("/signup")

    //RequestedBody -> takes JSON input and maps to User object
    public User signup(@RequestBody User user){
        // @RequestBody means: Convert incoming JSON -> User object
        // This wil call service layer which encrypts password
        return userServices.signup(user);// Calls business logic to signup
    }

    //-----------------API 2: LOGIN API ----------------
    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> credentials) {

        //Extract email ad password from JSON input
        String email = credentials.get("email");
        String password = credentials.get("password");

        //Call service layer to validate user credentials
        Optional<User> user = userServices.login(email, password);

        //If user present -> login successful else invalid credentials
        return user.isPresent() ? "Login Successful" : "Invalid Credentials";
    }
}
