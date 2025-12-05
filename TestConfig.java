package com.example.api.config;

public class TestConfig {

    private static final String DEFAULT_BASE_URL = "https://jsonplaceholder.typicode.com";

    public static String getBaseUrl() {
        return System.getProperty("baseUrl", DEFAULT_BASE_URL);
    }
}
