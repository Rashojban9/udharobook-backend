package com.rashoj.udharobook_backend.dto.requestDto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserReqDto {
    @NotBlank(message = "Shop Name Should not be null")
    private String shopName;
    @NotBlank(message = "Owner Name Should not be null")
    private String ownerName;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^(\\+\\d{1,3}[- ]?)?\\d{10}$",
            message = "Invalid phone number format"
    )
    private String phoneNumber;
    @Email(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Email should be in the right format"
    )
    @NotBlank(message = "Email should be required")
    private String email;
    @NotBlank(message = "required password")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,64}$",
            message = "Password must be 8-64 characters and include uppercase, lowercase, a number, and a special character (@$!%*?&)"
    )
    private String password;
    @NotBlank(message = "location required")
    private String location;
}
