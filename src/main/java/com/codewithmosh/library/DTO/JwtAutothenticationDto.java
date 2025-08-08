package com.codewithmosh.library.DTO;
import lombok.Data;

@Data
public class JwtAutothenticationDto {
    private String token;
    private String refreshToken;
}
