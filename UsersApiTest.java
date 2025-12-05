package com.example.api.tests;

import com.example.api.base.BaseApiTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UsersApiTest extends BaseApiTest {

    @Test
    @DisplayName("GET /users should return 200 and a non-empty list")
    void getAllUsers_shouldReturnList() {
        Response response = givenBaseRequest()
                .when()
                .get("/users")
                .then()
                .log().ifValidationFails()
                .extract()
                .response();

        assertEquals(200, response.statusCode());
        assertThat(response.jsonPath().getList("$"), is(not(empty())));
    }

    @Test
    @DisplayName("GET /users/1 should contain id=1 and have email field")
    void getUserById_shouldContainExpectedFields() {
        Response response = givenBaseRequest()
                .when()
                .get("/users/1")
                .then()
                .log().ifValidationFails()
                .extract()
                .response();

        assertEquals(200, response.statusCode());

        int id = response.jsonPath().getInt("id");
        String email = response.jsonPath().getString("email");

        assertEquals(1, id);
        assertThat(email, allOf(notNullValue(), containsString("@")));
    }
}
