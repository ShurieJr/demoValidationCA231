package shuuriye.demovalidationca231.DTO;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
public class updateRequestDto {
    @NotBlank(message = "Account name is required")
    private String accountName;

    @NotEmpty(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;
    @NotBlank(message = "Balance is required")
    @PositiveOrZero(message = "Balance must be a positive number")
    private double balance;
}
