package com.rashoj.udharobook_backend.dto.responseDto;

import lombok.*;

import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResDto {

    private String shopName;
    private String ownerName;
    private String phoneNumber;
    private String email;

    private String location;
}
