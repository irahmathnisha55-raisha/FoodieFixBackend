package com.foodiefix;

import com.foodiefix.security.JwtUtil;
import org.springframework.test.util.ReflectionTestUtils;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Basic TestNG suite validating JWT issuance and parsing, in line with
 * the SRS's specified "TestNG with Java Reflection API" testing strategy.
 */
public class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeMethod
    public void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secret", "FoodieFixSuperSecretKeyForHS256SigningAlgorithmMustBeLongEnough2024");
        ReflectionTestUtils.setField(jwtUtil, "expiration", 86400000L);
    }

    @Test
    public void generatedTokenEncodesUsernameAndRole() {
        String token = jwtUtil.generateToken("manager", "MANAGER");
        assertTrue(token != null && !token.isEmpty());
        assertEquals(jwtUtil.extractUsername(token), "manager");
        assertEquals(jwtUtil.extractRole(token), "MANAGER");
    }

    @Test
    public void tokenValidatesAgainstMatchingUsername() {
        String token = jwtUtil.generateToken("chef", "HEAD_CHEF");
        assertTrue(jwtUtil.validateToken(token, "chef"));
    }
}
