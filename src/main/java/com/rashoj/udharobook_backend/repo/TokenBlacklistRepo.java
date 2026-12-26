package com.rashoj.udharobook_backend.repo;

import com.rashoj.udharobook_backend.entity.TokenBlacklist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.UUID;

public interface TokenBlacklistRepo extends JpaRepository<TokenBlacklist, UUID> {
    boolean existsByToken(String token);
    void deleteByExpirationBefore(Date expiration);
}
