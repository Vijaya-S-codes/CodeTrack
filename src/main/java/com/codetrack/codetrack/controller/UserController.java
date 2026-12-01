
package com.codetrack.codetrack.controller;

import com.codetrack.codetrack.dto.LoginRequest;
import com.codetrack.codetrack.dto.RegisterRequest;
import com.codetrack.codetrack.dto.UserResponse;
import com.codetrack.codetrack.entity.User;
import com.codetrack.codetrack.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final SecurityContextRepository securityContextRepository;

    public UserController(
            UserService userService,
            AuthenticationManager authenticationManager,
            SecurityContextRepository securityContextRepository) {

        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.securityContextRepository = securityContextRepository;
    }

    @PostMapping("/register")
    public UserResponse registerUser(@RequestBody RegisterRequest request) {

        User savedUser = userService.registerUser(request);

        return new UserResponse(
            savedUser.getUserId(),
            savedUser.getFullName(),
            savedUser.getEmail()
        );
    }

    @PostMapping("/login")
    public UserResponse loginUser(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        securityContextRepository.saveContext(
            context, httpRequest, httpResponse
        );

        User loggedInUser = userService.getUserByEmail(request.getEmail());

        return new UserResponse(
            loggedInUser.getUserId(),
            loggedInUser.getFullName(),
            loggedInUser.getEmail()
        );
    }
}
