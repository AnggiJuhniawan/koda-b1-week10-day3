package com.koda.kodastore.auth.dtos;

public record TokenResponse(
        String accessToken,
        String tokenType,
        long expiresIn) {
    @Override
    public String toString() {
        return "TokenResponse[disembunyikan]";
    }
}
