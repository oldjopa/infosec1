package org.oldjopa.infosec1.controller;

import org.oldjopa.infosec1.controller.dto.LoginRequest;
import org.oldjopa.infosec1.controller.dto.LoginResponse;
import org.oldjopa.infosec1.model.User;
import org.oldjopa.infosec1.security.JwtUtils;
import org.oldjopa.infosec1.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;


@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    public AuthController(UserService userService, JwtUtils jwtUtils) {
        this.userService = userService;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody LoginRequest req) {
        Optional<User> userOpt = userService.findByUsername(req.getUsername());

        if (userOpt.isPresent() && userService.verify(userOpt.get(), req.getPassword())) {
            String token = jwtUtils.generateToken(req.getUsername());
            return ResponseEntity.ok(new LoginResponse(token));
        }

        return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
    }
}