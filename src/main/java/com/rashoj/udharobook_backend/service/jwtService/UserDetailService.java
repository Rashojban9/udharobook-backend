package com.rashoj.udharobook_backend.service.jwtService;

import com.rashoj.udharobook_backend.entity.User;
import com.rashoj.udharobook_backend.enums.UserRole;
import com.rashoj.udharobook_backend.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserDetailService implements UserDetailsService {
    private final UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=userRepo.findByEmail(username).orElseThrow(()->new UsernameNotFoundException(username));
        List<GrantedAuthority> authorities=List.of(new SimpleGrantedAuthority("ROLE_USER"));
        return new CustomUserDetail(user.getId(),user.getEmail(),user.getPassword(), UserRole.CUSTOMER,authorities);
    }
}
