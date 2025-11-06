package br.com.serratec.security;

import java.util.Date;
import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
	
	@Value("${auth.jwt-secret}")
	private String jwtSecret;

	@Value("${auth.jwt-expiration-miliseg}")
	private Long jwtExpirationMiliseg;

	private SecretKey secretKey;

	@PostConstruct
	public void init() {
		// Inicializa a chave
		this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());
	}

	public String generateToken(String username) {
		return Jwts.builder().setSubject(username)
				.setExpiration(new Date(System.currentTimeMillis() + this.jwtExpirationMiliseg)).signWith(secretKey)
				.compact();
	}

	// Este método agora lida com exceções
	public Claims getClaims(String token) {
		try {
			return Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token).getBody();
		} catch (SignatureException | MalformedJwtException | UnsupportedJwtException | IllegalArgumentException e) {
			// Token inválido (assinatura, formato, etc.)
			System.err.println("Token JWT inválido: " + e.getMessage());
			return null;
		} catch (ExpiredJwtException e) {
			// Token expirado
			System.err.println("Token JWT expirado: " + e.getMessage());
			return null;
		}
	}

	public boolean isValidToken(String token) {
		Claims claims = getClaims(token); // Agora retorna null se for inválido
		if (claims != null) {
			String username = claims.getSubject();
			Date expirationDate = claims.getExpiration();
			Date now = new Date(System.currentTimeMillis());
			if (username != null && expirationDate != null && now.before(expirationDate)) {
				return true;
			}
		}
		return false;
	}

	public String getUsername(String token) {
		Claims claims = getClaims(token);
		if (claims != null) {
			return claims.getSubject();
		}
		return null;
	}

}