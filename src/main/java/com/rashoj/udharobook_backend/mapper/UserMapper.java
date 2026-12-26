package com.rashoj.udharobook_backend.mapper;

import com.rashoj.udharobook_backend.dto.requestDto.UserReqDto;
import com.rashoj.udharobook_backend.dto.responseDto.UserResDto;
import com.rashoj.udharobook_backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserReqDto userReqDto,User user) {
user.setShopName(userReqDto.getShopName());
user.setOwnerName(userReqDto.getOwnerName());
user.setPhoneNumber(userReqDto.getPhoneNumber());
user.setEmail(userReqDto.getEmail());
user.setPassword(userReqDto.getPassword());
user.setLocation(userReqDto.getLocation());
return user;
    }
    public UserResDto toDto(User user) {
        UserResDto userResDto = new UserResDto();
        userResDto.setShopName(user.getShopName());
        userResDto.setOwnerName(user.getOwnerName());
        userResDto.setPhoneNumber(user.getPhoneNumber());
        userResDto.setEmail(user.getEmail());
        userResDto.setLocation(user.getLocation());
        return  userResDto;
    }

}
