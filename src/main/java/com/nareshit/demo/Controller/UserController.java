package com.nareshit.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.nareshit.demo.Service.UserService;
import com.nareshit.demo.Dto.LoginDto;
import com.nareshit.demo.Dto.UserDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/register")
@Tag(name = "User APIs", description = "Information about User Registration, Login, and Retrieval")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    // ---------------------- Create User ----------------------
    @PostMapping("/createuser")
    @Operation(summary = "Create a new user", description = "Registers a new user in the system")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "User created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid user data")
    })
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        log.info("Received request to create user: {}", userDto);

        UserDto createdUser = userService.createUser(userDto);
        log.info("User created successfully with ID: {}", createdUser.getId());

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // ---------------------- Get User by ID ----------------------
    @GetMapping("/user/{id}")
    @Operation(summary = "Get user by ID", description = "Retrieves a user by their unique ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "User found"),
        @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        log.info("Fetching user with ID: {}", id);

        UserDto userDto = userService.getUserById(id);
        log.info("User retrieved successfully: {}", userDto);

        return ResponseEntity.ok(userDto);
    }

    // ---------------------- Get All Users ----------------------
    @GetMapping("/allusers")
    @Operation(summary = "Get all users", description = "Returns a list of all registered users")
    @ApiResponse(responseCode = "200", description = "List of users retrieved")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        log.info("Fetching all registered users");

        List<UserDto> users = userService.getAllUsers();
        log.info("Total users retrieved: {}", users.size());

        return ResponseEntity.ok(users);
    }

    // ---------------------- Login ----------------------
    @PostMapping("/userlogin")
    @Operation(summary = "Login user", description = "Validates user login credentials")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Login successful"),
        @ApiResponse(responseCode = "401", description = "Invalid credentials")
    })
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto) {
        log.info("Login attempt for email: {}", loginDto.getEmail());

        try {
            UserDto userDto = userService.login(loginDto.getEmail(), loginDto.getPassword());
            log.info("Login successful for user: {}", userDto.getFirstname());
            return ResponseEntity.ok("Login Successful for User: " + userDto.getFirstname());
        } catch (Exception e) {
            log.error("Login failed for email: {} - Reason: {}", loginDto.getEmail(), e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Login Failed: " + e.getLocalizedMessage());
        }
    }
}
