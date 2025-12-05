package com.example.api.base;

import com.example.api.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseApiTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = TestConfig.getBaseUrl();
    }

    protected RequestSpecification givenBaseRequest() {
        return RestAssured
                .given()
                .contentType("application/json")
                .accept("application/json");
    }
}
