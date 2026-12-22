package uz.pdp.entity;

import lombok.*;
import uz.pdp.enums.Role;
import uz.pdp.enums.Status;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class AuthUser {

    private Integer id;

    private String fullName;
    private String username;
    private String password;

    private Role role;

    private Status status;

}
