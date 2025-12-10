package com.qsn.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Date;

@ConfigurationProperties(prefix = "qsn.jwt")
@Component
@Data
public class JWTUtils {

    private String secret;
    private long expire;
    private String header;

    /**
     * jwt token
     */
    public String generateToken(int userid, String username) {
        Date expireDate = new Date(System.currentTimeMillis() + expire * 1000);

        return Jwts.builder()
                // header
                .setHeaderParam("typ", "JWT")
                .setHeaderParam("alg", "HS256")
                // payload
                .claim(Constant.USER_NAME, username)
                .claim(Constant.USER_ID, userid)
                .setSubject("qsn.com")
                .setExpiration(expireDate)
                // signature
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    /**
     * Resolve token to get information in the token payload
     * @param token
     * @return
     */
    public Claims getClaimByToken(String token) {
        Claims claims;
        try {
            claims = Jwts.parser()
                    .setSigningKey(secret)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            claims = null;
        }
        return claims;
    }

    /**
     * Check if the token is expired
     * @return true：expired
     */
    public boolean isTokenExpired(Date expiration) {
        return expiration.before(new Date());
    }

}
