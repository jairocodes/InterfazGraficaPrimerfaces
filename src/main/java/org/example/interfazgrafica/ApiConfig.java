package org.example.interfazgrafica;

public final class ApiConfig {

    public static final String BASE_URL = System.getenv().getOrDefault("API_BASE_URL", "http://localhost:8081");

    private ApiConfig() {
    }
}
