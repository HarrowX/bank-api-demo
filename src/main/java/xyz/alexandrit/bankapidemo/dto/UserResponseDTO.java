package xyz.alexandrit.bankapidemo.dto;

import lombok.Data;
import xyz.alexandrit.bankapidemo.enums.UserRoles;

@Data
public class UserResponseDTO {

    private Long id;
    private String username;
    private UserRoles role;
}
