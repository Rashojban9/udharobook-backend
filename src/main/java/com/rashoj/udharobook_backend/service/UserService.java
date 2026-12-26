package com.rashoj.udharobook_backend.service;

import com.rashoj.udharobook_backend.dto.requestDto.LoginReqDto;
import com.rashoj.udharobook_backend.dto.requestDto.PasswordReqDto;
import com.rashoj.udharobook_backend.dto.requestDto.UserReqDto;
import com.rashoj.udharobook_backend.dto.responseDto.UserResDto;
import com.rashoj.udharobook_backend.entity.User;
import com.rashoj.udharobook_backend.jwtConfig.JwtUtils;
import com.rashoj.udharobook_backend.mapper.UserMapper;
import com.rashoj.udharobook_backend.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;
    private  final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final TokenBlacklistService tokenBlacklistService;
    @Transactional
    public String signUp(UserReqDto userReqDto){
        if(userRepo.findByEmail(userReqDto.getEmail()).isPresent()){
            throw new  RuntimeException("Email already exists");
        }
        User user=userMapper.toEntity(userReqDto,new User());
        user.setPassword(passwordEncoder.encode(userReqDto.getPassword()));
        userRepo.save(user);
        return "Signup successfully";
    }
    @Transactional(readOnly = true)
    public String login(LoginReqDto loginReqDto){
        final User user=userRepo.findByEmail(loginReqDto.getEmail()).orElseThrow(()-> new RuntimeException("User Not found with this email"));

    if(!passwordEncoder.matches(loginReqDto.getPassword(),user.getPassword())){
        throw new IllegalArgumentException("Passwords don't match");
    }
    authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginReqDto.getEmail(),loginReqDto.getPassword()));
    return jwtUtils.generateToken(loginReqDto.getEmail());

    }
    @Transactional
    public String updatePassword(PasswordReqDto passwordReqDto,String email){
        if(!passwordReqDto.getPassword().equals(passwordReqDto.getConfirmPassword())){
            throw new  RuntimeException("Passwords don't match");
        }
        User user=userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("User Not found with this email"));
        user.setPassword(passwordEncoder.encode(passwordReqDto.getPassword()));
        userRepo.save(user);
        return "password changed successfully";
    }
    @Transactional
    public String updateProfile(UserReqDto userReqDto,String email){
        User user=userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("User Not found with this email"));
        userRepo.save(userMapper.toEntity(userReqDto,user));
        return "User updated successfully";
    }
    @Transactional
    public String logout(String authHeader){
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid token");

        }
        String token=authHeader.substring(7).trim();
        Date expiry=jwtUtils.getExpiration(token);
        tokenBlacklistService.blackListToken(token,expiry);
        return "Logout successfully";
    }
    @Transactional(readOnly = true)
    public UserResDto getProfile(String email){
        User user =userRepo.findByEmail(email).orElseThrow(()-> new RuntimeException("User Not found with this email"));
        return userMapper.toDto(user);
    }
}
