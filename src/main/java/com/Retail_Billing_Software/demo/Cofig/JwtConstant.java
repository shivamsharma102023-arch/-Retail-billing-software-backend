package com.Retail_Billing_Software.demo.Cofig;

public class JwtConstant {

    public static final String JWT_HEADER = "Authorization";

    public static final String SECRET_KEY = loadSecret();

    private static String loadSecret() {
        String secret = System.getenv("JWT_SECRET");

        if (secret == null || secret.isBlank()) {
            throw new IllegalStateException("JWT_SECRET environment variable is missing");
        }

        return secret;
    }
}