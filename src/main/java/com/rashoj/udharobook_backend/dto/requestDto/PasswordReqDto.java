package com.rashoj.udharobook_backend.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PasswordReqDto {
    @NotBlank(message = "required password")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,64}$",
            message = "Password must be 8-64 characters and include uppercase, lowercase, a number, and a special character (@$!%*?&)"
    )
    private String password;
    @NotBlank(message = "required password")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,64}$",
            message = "Password must be 8-64 characters and include uppercase, lowercase, a number, and a special character (@$!%*?&)"
    )
    private String confirmPassword;

}
