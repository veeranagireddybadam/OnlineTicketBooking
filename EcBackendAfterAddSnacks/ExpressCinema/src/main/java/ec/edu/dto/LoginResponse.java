package ec.edu.dto;

import java.util.Date;

import ec.edu.model.Role;
import lombok.Data;

@Data
public class LoginResponse {

    private String token;
    private int userId;
    private String userName;
    private String email;
    private String phone;
    private Date createdAt;
    private Date updatedAt;
    private Role role;
}

