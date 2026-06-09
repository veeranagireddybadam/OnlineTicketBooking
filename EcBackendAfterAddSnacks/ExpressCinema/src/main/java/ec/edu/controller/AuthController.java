package ec.edu.controller;

import ec.edu.dto.LoginRequest;
import ec.edu.dto.LoginResponse;
import ec.edu.model.User;
import ec.edu.repository.UserRepository;
import ec.edu.security.JwtUtil;
import ec.edu.service.UserDetailsImpl;
import ec.edu.annotation.AuditLog;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin
@Tag(name = "Authentication", description = "API endpoints for user authentication and authorization")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    @AuditLog(action = "USER_LOGIN",
               description = "User login authentication")
    @Operation(summary = "User Login", description = "Authenticate user with email and password and return JWT token")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Login successful", 
                   content = @Content(mediaType = "application/json", 
                   schema = @Schema(implementation = LoginResponse.class))),
        @ApiResponse(responseCode = "400", description = "Invalid credentials", 
                   content = @Content),
        @ApiResponse(responseCode = "404", description = "User not found", 
                   content = @Content)
    })
    public ResponseEntity<LoginResponse> login(
            @Parameter(description = "Login credentials", required = true) 
            @RequestBody LoginRequest request) {

        try {
            // Authenticate using Spring Security AuthenticationManager
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            // Get authenticated user
            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("Invalid email"));

            UserDetails userDetails = new UserDetailsImpl(user);
            String token = jwtUtil.generateToken(userDetails);

            LoginResponse response = new LoginResponse();
            response.setToken(token);
            response.setUserId(user.getUserId());
            response.setUserName(user.getUserName());
            response.setEmail(user.getEmail());
            response.setPhone(user.getPhone());
            response.setCreatedAt(user.getCreatedAt());
            response.setUpdatedAt(user.getUpdatedAt());
            response.setRole(user.getRole());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            // Failed login attempts will be logged by @AuditLog with FAILURE status
            throw e;
        }
    }

//    @PostMapping("/logout")
//    @AuditLog(action = "USER_LOGOUT",
//               description = "User logout session termination")
//    @Operation(summary = "User Logout", description = "Logout user and invalidate session")
//    @ApiResponses(value = {
//        @ApiResponse(responseCode = "200", description = "Logout successful",
//                   content = @Content),
//        @ApiResponse(responseCode = "400", description = "Invalid request",
//                   content = @Content)
//    })
//    public ResponseEntity<String> logout(
//            @Parameter(description = "Logout request", required = false)
//            @RequestBody(required = false) Map<String, Object> request) {
//        return ResponseEntity.ok("Logout successful");
//    }

}

