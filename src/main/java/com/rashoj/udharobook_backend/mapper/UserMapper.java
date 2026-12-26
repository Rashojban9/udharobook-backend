package com.rashoj.udharobook_backend.mapper;

import com.rashoj.udharobook_backend.dto.requestDto.UserReqDto;
import com.rashoj.udharobook_backend.dto.responseDto.UserResDto;
import com.rashoj.udharobook_backend.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserReqDto userReqDto, User user) {
        if (userReqDto.getShopName() != null) user.setShopName(userReqDto.getShopName());
        if (userReqDto.getOwnerName() != null) user.setOwnerName(userReqDto.getOwnerName());
        if (userReqDto.getPhoneNumber() != null) user.setPhoneNumber(userReqDto.getPhoneNumber());
        if (userReqDto.getEmail() != null) user.setEmail(userReqDto.getEmail());
        if (userReqDto.getLocation() != null) user.setLocation(userReqDto.getLocation());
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
