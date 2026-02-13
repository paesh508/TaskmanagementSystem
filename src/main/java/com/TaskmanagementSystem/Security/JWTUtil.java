package com.TaskmanagementSystem.Security;

import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.TaskmanagementSystem.Entity.Permission;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtil {

    private final Key key;
    private final long expirationTokenMS = 1000L * 60 * 60 * 24; // 24 hours

    public JWTUtil() {
        String secret = System.getenv("JWT_SECRET");
        if (secret == null || secret.isEmpty()) {
            // Ensure at least 32 bytes
            secret = "ReplaceThisWithAVerySecretKeyReplaceThisWithAVerySecretKey";
        }
        key = Keys.hmacShaKeyFor(secret.getBytes());
    }

    // ✅ Accept UserDetails (Spring Security)
    public String generateToken(UserDetails userDetails) {

        // Extract role as the first authority (assumes single role)
        String role = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("USER");

        // Permissions from your config using role string
        Set<Permission> permissions = RolePermissionConfig.getPermission().get(role);
        if (permissions == null) permissions = Set.of();

        List<String> permissionNames = permissions.stream()
                .map(Permission::name)
                .collect(Collectors.toList());

        Date now = new Date();
        Date expiry = new Date(now.getTime() + expirationTokenMS);

        return Jwts.builder()
                .setSubject(userDetails.getUsername()) // username instead of email
                .claim("role", role)
                .claim("permissions", permissionNames)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    public String getSubject(String token) {
        return getClaims(token).getSubject();
    }

    public Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Extract role + permissions from token
    public Set<String> getRolesAndPermissions(String token) {
        Claims claims = getClaims(token);

        String role = claims.get("role", String.class);
        List<String> permissions = claims.get("permissions", List.class);

        Set<String> all = permissions.stream().collect(Collectors.toSet());
        all.add(role);

        return all;
    }
}
