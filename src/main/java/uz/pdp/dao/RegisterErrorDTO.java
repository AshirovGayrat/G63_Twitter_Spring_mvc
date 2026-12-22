package uz.pdp.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterErrorDTO {

    private String fullName;
    private String username;
    private String password;

}
