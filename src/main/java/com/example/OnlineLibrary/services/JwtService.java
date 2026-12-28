package com.example.OnlineLibrary.services;

import com.example.OnlineLibrary.entity.User;
import com.example.OnlineLibrary.repositories.TokenRepository;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {
    @Value("${secret_key}")
    private String secretKey;

    @Value("${access_token_expiration}")
    private Long accessTokenExpiration;

    @Value("${refresh_token_expiration}")
    private Long refreshTokenExpiration;

    private final TokenRepository tokenRepository;


    private SecretKey getSigningKey(){//ключ подписи
        byte[] keyBytes = Decoders.BASE64URL.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    private String generateToken(User user, long expirationTime){
        JwtBuilder builder = Jwts.builder()
                .subject(user.getUsername())//установка уникальной информации, установка субъекта(username)
                .issuedAt(new Date(System.currentTimeMillis()))//время создания
                .expiration(new Date(System.currentTimeMillis() + expirationTime))//время истечения
                .signWith(getSigningKey());//подписываем токен с помощью секретного ключа
        return builder.compact();//метод компакт создает и возвращает токен в виде строки, который является компактным, url безопасным
    }

    public String generateRefreshToken(User user){
        return generateToken(user, accessTokenExpiration);
    }
    public String generateAccessToken(User user){
        return generateToken(user, refreshTokenExpiration);
    }
    //метод для получения всех данных их токена
    private Claims extractAllClaims(String token){
        JwtParserBuilder parser = Jwts.parser();//разбор и проверка токена
        parser.verifyWith(getSigningKey());//проверка подписи токена, токен подписанный корректным ключом будет считаться корректным токеном
        return parser.build()//завершаем настройку парсера, создавая готовый объект для разбора
                .parseSignedClaims(token)//разбор переданного токена, проверяя его подпись и данные, если подпись не действительна -> исключение
                .getPayload();//извлекаем полезные данные
    }
    public <T> T extractClaim(String token, Function<Claims, T> resolver) {

        Claims claims = extractAllClaims(token);

        return resolver.apply(claims);
    }
    //метод для извлечения имени пользователя
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }
    //метод для извлечения даты истечения токена
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }
    //метод для проверки действительности токена
    private boolean isAccessTokenExpired(String token) {
        return !extractExpiration(token).before(new Date());
    }

    public boolean isValid(String token, UserDetails user) {

        String username = extractUsername(token);

        boolean isValidToken = tokenRepository.findByAccessToken(token)
                .map(t -> !t.isLoggedOut()).orElse(false);

        return username.equals(user.getUsername())
                && isAccessTokenExpired(token)
                && isValidToken;
    }

    public boolean isValidRefresh(String token, User user) {

        String username = extractUsername(token);

        boolean isValidRefreshToken = tokenRepository.findByRefreshToken(token)
                .map(t -> !t.isLoggedOut()).orElse(false);

        return username.equals(user.getUsername())
                && isAccessTokenExpired(token)
                && isValidRefreshToken;
    }





    public JwtService(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }
}
