package com.aipromptmanager.backend.service;

import com.aipromptmanager.backend.model.User;
import com.aipromptmanager.backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public int registerUser(String username, String email, String password){

        if(username == null || username.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username cannot be empty.");
        }
        if(email == null || email.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email cannot be empty.");
        }
        if(password == null || password.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password cannot be empty.");
        }

        if(userRepository.existsByUsername(username)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username is already taken.");
        }

        if(userRepository.existsByEmail(email)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email is already registered.");
        }

        String hashPassword = passwordEncoder.encode(password);

        User user = new User(username, email, hashPassword);

        return userRepository.saveUser(user);

    }

    public User loginUser(String email, String password){

        if(email == null || email.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email cannot be empty.");
        }
        if(password == null || password.isBlank()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password cannot be empty.");
        }

        Optional<User> user = userRepository.findByEmail(email);

        if(user.isEmpty()){
            throw new ResponseStatusException( HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }

        if(!passwordEncoder.matches(password, user.get().getHashPassword())){
            throw new ResponseStatusException( HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }

        return user.get();

    }

    public User getUserById(int userId){

        Optional<User> user = userRepository.findById(userId);

        if(user.isEmpty()){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found.");
        }

        return user.get();
    }

}
