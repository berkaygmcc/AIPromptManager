package com.aipromptmanager.backend.controller;

import com.aipromptmanager.backend.dto.LoginRequest;
import com.aipromptmanager.backend.dto.RegisterRequest;
import com.aipromptmanager.backend.dto.UserResponse;
import com.aipromptmanager.backend.model.User;
import com.aipromptmanager.backend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public int register(@RequestBody RegisterRequest request){

        int userId = userService.registerUser(request.getUsername(), request.getEmail(), request.getPassword());

        return userId;
    }

    @PostMapping("/login")
    public UserResponse login(@RequestBody LoginRequest request, HttpServletRequest httpRequest){

        User user = userService.loginUser(request.getEmail(), request.getPassword());

        HttpSession session = httpRequest.getSession(true);

        session.setAttribute("userId", user.getId());

        UserResponse response = new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getCreatedAt());

        return response;
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout(HttpServletRequest httpRequest){

        HttpSession session = httpRequest.getSession(false);

        if(session != null){
            session.invalidate();
        }

    }

    @GetMapping("/me")
    public UserResponse getCurrentUser(HttpServletRequest httpRuest){

        HttpSession session = httpRuest.getSession(false);

        if(session == null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not logged in.");
        }

        Integer userId = (Integer) session.getAttribute("userId");

        if(userId == null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "You are not logged in.");
        }

        User user = userService.getUserById(userId);

        UserResponse response = new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getCreatedAt());

        return response;
    }

}
