package com.rashoj.udharobook_backend.controller;

import com.rashoj.udharobook_backend.dto.requestDto.LoginReqDto;
import com.rashoj.udharobook_backend.dto.requestDto.PasswordReqDto;
import com.rashoj.udharobook_backend.dto.requestDto.UserReqDto;
import com.rashoj.udharobook_backend.route.UserRoute;
import com.rashoj.udharobook_backend.service.UserService;
import com.rashoj.udharobook_backend.utils.globalResponse.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping(UserRoute.REGISTER)
    public ResponseEntity<?>signUp(@Valid @RequestBody UserReqDto userReqDto){
        return Response.created("User created Successfully",userService.signUp(userReqDto));

    }
    @PostMapping(UserRoute.LOGIN)
    public ResponseEntity<?> login(@Valid @RequestBody LoginReqDto loginReqDto){
        return Response.success("User Login Successfully",userService.login(loginReqDto));
    }
    @GetMapping(UserRoute.LOGOUT)
    public ResponseEntity<?>logout(@RequestHeader("Authorization") String authHeader){
        return Response.success("Logout Successfully",userService.logout(authHeader));

    }
    @PutMapping(UserRoute.UPDATE_PASSWORD)
    public ResponseEntity<?> updatePassword(@Valid @RequestBody PasswordReqDto passwordReqDto, Authentication authentication){
        String email=authentication.getName();
        return Response.success("Updated password successfully",userService.updatePassword(passwordReqDto,email));
    }
    @PatchMapping(UserRoute.UPDATE_PROFILE)
    public ResponseEntity<?> updateProfile(@Valid @RequestBody UserReqDto userReqDto, Authentication authentication){
        String email=authentication.getName();
        return Response.success("Updated profile successfully",userService.updateProfile(userReqDto,email));
    }
    @GetMapping(UserRoute.GET_PROFILE)
    public ResponseEntity<?> getProfile(Authentication authentication){
        String email=authentication.getName();
        return Response.success("Profile successfully",userService.getProfile(email));
    }
}
