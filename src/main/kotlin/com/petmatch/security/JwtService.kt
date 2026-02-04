package com.petmatch.security

import com.petmatch.config.JwtProperties
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets
import java.time.Instant
import java.time.temporal.ChronoUnit
import java.util.Date
import java.util.UUID

@Service
class JwtService(private val props: JwtProperties) {
    private val key = Keys.hmacShaKeyFor(props.secret.toByteArray(StandardCharsets.UTF_8))

    fun generateAccessToken(userId: UUID): String {
        val now = Instant.now()
        val exp = now.plus(props.accessTtlMin, ChronoUnit.MINUTES)
        return Jwts.builder()
            .issuer(props.issuer)
            .subject(userId.toString())
            .issuedAt(Date.from(now))
            .expiration(Date.from(exp))
            .signWith(key)
            .compact()
    }

    fun generateRefreshToken(userId: UUID): String {
        val now = Instant.now()
        val exp = now.plus(props.refreshTtlDays, ChronoUnit.DAYS)
        return Jwts.builder()
            .issuer(props.issuer)
            .subject(userId.toString())
            .issuedAt(Date.from(now))
            .expiration(Date.from(exp))
            .signWith(key)
            .compact()
    }

    fun parseUserId(token: String): UUID {
        val claims = Jwts.parser()
            .verifyWith(key)
            .build()
            .parseSignedClaims(token)
        return UUID.fromString(claims.payload.subject)
    }

    fun getAccessTtlSeconds(): Long = props.accessTtlMin * 60
}
