package ec.edu.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ec.edu.dto.UserDTO;
import ec.edu.model.LoginDetails;
import ec.edu.model.User;
import ec.edu.service.UserService;
import ec.edu.annotation.AuditLog;
@CrossOrigin
@RestController
@Tag(name = "User Management", description = "API endpoints for managing user accounts and authentication")
public class UserController {
	
	
	@Autowired
	private UserService userService;
	
	

//	@Operation(summary = "Create User", description = "Create a new user account")
//	@ApiResponses(value = {
//	    @ApiResponse(responseCode = "201", description = "User created successfully",
//	               content = @Content(mediaType = "application/json",
//	               schema = @Schema(implementation = User.class))),
//	    @ApiResponse(responseCode = "400", description = "Invalid user data", content = @Content),
//	    @ApiResponse(responseCode = "409", description = "Email already exists", content = @Content)
//	})

    @Operation(summary = "New User Creation", security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Admin Registered successfully", content = {
                    @Content(mediaType = "application/json") }),
            @ApiResponse(responseCode = "400", description = "If any error", content = @Content) })
    @PostMapping("/createUser")
	public ResponseEntity<User> createUser(
	        @Parameter(description = "User details", required = true) 
	        @RequestBody UserDTO userDTO){
		User user=userService.createUser(userDTO);
		return new ResponseEntity<>(user,HttpStatus.CREATED);
	}
	
	@GetMapping("/fetchallusers")
	@Operation(summary = "Get All Users", description = "Retrieve a list of all users")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Users retrieved successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = List.class)))
	})
	public ResponseEntity<List<UserDTO>> fetchallusers(){
		List<UserDTO> userDTOs=userService.fetchallusers();
		return new ResponseEntity<>(userDTOs,HttpStatus.OK);

	}
	
	@GetMapping("/fetchoneuser/{userId}")
	@Operation(summary = "Get User by ID", description = "Retrieve a specific user by their ID")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "User found", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = UserDTO.class))),
	    @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
	})
	public ResponseEntity<UserDTO> getoneuser(
	        @Parameter(description = "ID of the user to retrieve", required = true) 
	        @PathVariable int userId){
		UserDTO userDTO=userService.getoneuser(userId);
		return new ResponseEntity<>(userDTO,HttpStatus.OK);
	}
	
	@PutMapping("/updateuser/{userId}")
	@Operation(summary = "Update User", description = "Update an existing user's details")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "User updated successfully", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = User.class))),
	    @ApiResponse(responseCode = "404", description = "User not found", content = @Content),
	    @ApiResponse(responseCode = "400", description = "Invalid user data", content = @Content)
	})
	public ResponseEntity<User> updateuser(
	        @Parameter(description = "Updated user details", required = true) 
	        @RequestBody UserDTO userDTO,  
	        @Parameter(description = "ID of the user to update", required = true) 
	        @PathVariable int userId){
		User user=userService.updateuser(userDTO,userId);
		return new ResponseEntity<>(user,HttpStatus.OK);

	}
	
	@DeleteMapping("/deleteuser/{userId}")
	@Operation(summary = "Delete User", description = "Delete a user account by their ID")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "User deleted successfully"),
	    @ApiResponse(responseCode = "404", description = "User not found", content = @Content)
	})
	public ResponseEntity<String> deleteuser(
	        @Parameter(description = "ID of the user to delete", required = true) 
	        @PathVariable int userId){
		userService.deleteuser(userId);
		return new ResponseEntity<>("deleted user id"+userId,HttpStatus.OK);
	}
	@PostMapping("/checkuser")
	@Operation(summary = "Check User Credentials", description = "Validate user login credentials")
	@ApiResponses(value = {
	    @ApiResponse(responseCode = "200", description = "Credentials validated", 
	               content = @Content(mediaType = "application/json", 
	               schema = @Schema(implementation = User.class))),
	    @ApiResponse(responseCode = "401", description = "Invalid credentials", content = @Content)
	})
	public ResponseEntity<User> checkUser(
	        @Parameter(description = "Login credentials", required = true) 
	        @RequestBody LoginDetails loginDetails){
		User user=userService.checkUser(loginDetails.getEmail(),loginDetails.getPassword());
		return new ResponseEntity<>(user,HttpStatus.OK);
	}
	

    @GetMapping("/check-email/{email}")
    @Operation(summary = "Check Email Availability", description = "Check if an email address is already registered")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Email is available"),
        @ApiResponse(responseCode = "409", description = "Email already exists")
    })
    public ResponseEntity<String> checkEmail(
            @Parameter(description = "Email address to check", required = true) 
            @PathVariable String email) {
        boolean exists = userService.checkEmailExists(email);
        if (exists) {
            return new ResponseEntity<>("Email already exists.", HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>("Email is available.", HttpStatus.OK);
        }
    }

	

}
