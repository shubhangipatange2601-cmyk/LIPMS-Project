package com.lipms.lipms.security.validator;

import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2ErrorCodes;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
public class TokenRevocationValidator
        implements OAuth2TokenValidator<Jwt> {

    private final StringRedisTemplate redisTemplate;

    public TokenRevocationValidator(
            StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public OAuth2TokenValidatorResult validate(Jwt jwt) {

        String tokenId = jwt.getId();
        String sessionId = jwt.getClaimAsString("sid");
        String subject = jwt.getSubject();

        if (tokenId == null || tokenId.isBlank()
                || subject == null || subject.isBlank()) {
            return invalidToken();
        }

        try {
            if (isRevoked("revoked:token:" + tokenId)) {
                return invalidToken();
            }

            if (sessionId != null && !sessionId.isBlank()
                    && isRevoked("revoked:session:" + sessionId)) {
                return invalidToken();
            }

            if (isRevoked("revoked:user:" + subject)) {
                return invalidToken();
            }

            return OAuth2TokenValidatorResult.success();

        } catch (DataAccessException exception) {
            return invalidToken();
        }
    }

    private boolean isRevoked(String key) {

        Boolean revoked = redisTemplate.hasKey(key);

        if (revoked == null) {
            return true;
        }

        return revoked;
    }

    private OAuth2TokenValidatorResult invalidToken() {

        OAuth2Error error = new OAuth2Error(
                OAuth2ErrorCodes.INVALID_TOKEN,
                "Access token is invalid or revoked",
                null
        );

        return OAuth2TokenValidatorResult.failure(error);
    }
}