package com.rashoj.udharobook_backend.service;

import com.rashoj.udharobook_backend.entity.TokenBlacklist;
import com.rashoj.udharobook_backend.repo.TokenBlacklistRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@RequiredArgsConstructor
@Service
public class TokenBlacklistService {
    private final TokenBlacklistRepo  tokenBlacklistRepo;
    @Transactional
    public void blackListToken(String  token, Date expiration){
        TokenBlacklist tokenBlacklist = new TokenBlacklist();
        tokenBlacklist.setToken(token);
        tokenBlacklist.setExpiration(expiration);
        tokenBlacklistRepo.save(tokenBlacklist);
    }
    @Transactional(readOnly = true)
    public boolean existsByToken(String token){
        return tokenBlacklistRepo.existsByToken(token);
    }
    @Transactional
    @Scheduled(cron = "0 0 0 * * *")
    public void cleanExipiredTokens(){
        tokenBlacklistRepo.deleteByExpirationBefore(new Date());
    }
}
