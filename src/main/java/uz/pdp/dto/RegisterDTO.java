package uz.pdp.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterDTO {

    @NotBlank(message = "full name required")
    private String fullName; // null  ""   "    "

    @NotBlank(message = "username required")
    private String username;

    @NotBlank(message = "password required")
    @Length(min = 3, max = 50, message = "password length min=3, max=50")
    private String password; // "12"


}
