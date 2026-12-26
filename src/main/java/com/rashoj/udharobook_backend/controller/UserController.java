package com.rashoj.udharobook_backend.controller;

import com.rashoj.udharobook_backend.dto.requestDto.LoginReqDto;
import com.rashoj.udharobook_backend.dto.requestDto.UserReqDto;
import com.rashoj.udharobook_backend.route.UserRoute;
import com.rashoj.udharobook_backend.service.UserService;
import com.rashoj.udharobook_backend.utils.globalResponse.Response;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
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
}
