package com.codewithmosh.library.security.jwt;
import com.codewithmosh.library.DTO.JwtAutothenticationDto;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Configuration
public class JwtService {


    private static final Logger LOGGER = LogManager.getLogger(JwtService.class);

    @Value("85a080d797ae5c7a358885d566920cb814024ad76f402612ff2fe9e764286b4d")
    private String jwtsecret;

    public JwtAutothenticationDto generateAuthToken(String username) {

        JwtAutothenticationDto jwtDto = new JwtAutothenticationDto();
        jwtDto.setToken(generateJwtToken(username));
        jwtDto.setRefreshToken(generateRefreshToken(username));
        return jwtDto;
    }

    public JwtAutothenticationDto refreshToken(String username, String refreshToken) {
        JwtAutothenticationDto jwtDto = new JwtAutothenticationDto();
        jwtDto.setToken(generateJwtToken(username));
        jwtDto.setRefreshToken(refreshToken);
        return jwtDto;
    }

    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSingInKey())
                .build()
                .parseSignedClaims( token)
                .getPayload();
                return claims.getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSingInKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            return true;
        } catch (ExpiredJwtException  e) {
            LOGGER.error("Token expired", e);
        } catch (UnsupportedJwtException  exU){
            LOGGER.error("Unsupported token", exU);
        } catch (MalformedJwtException exM){
            LOGGER.error("Malformed Jwtexeption", exM);
        } catch (SecurityException exS){
            LOGGER.error("Security Exception", exS);
        } catch (Exception  ex){
            LOGGER.error("Token not valis", ex);
        }
        return false;
    }
    private String generateJwtToken(String username) {
        Date data = Date.from(LocalDateTime.now().plusMinutes(7).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(data)
                .signWith(getSingInKey())
                .compact();
    }


    private String generateRefreshToken(String username) {
        Date data = Date.from(LocalDateTime.now().plusDays(7).atZone(ZoneId.systemDefault()).toInstant());
        return Jwts.builder()
                .setSubject(username)
                .setExpiration(data)
                .signWith(getSingInKey())
                .compact();
    }

    private SecretKey getSingInKey() {
        byte[]keyBytes = Decoders.BASE64.decode(jwtsecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }



}
