package com.example.api.tests;

import com.example.api.base.BaseApiTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class PostsApiTest extends BaseApiTest {

    @Test
    @DisplayName("GET /posts should return 200 and a list of posts")
    void getAllPosts_shouldReturnList() {
        Response response = givenBaseRequest()
                .when()
                .get("/posts")
                .then()
                .log().ifValidationFails()
                .extract()
                .response();

        assertEquals(200, response.statusCode());
        assertThat(response.jsonPath().getList("$"), is(not(empty())));
    }

    @Test
    @DisplayName("POST /posts should return 201 (or 200) with created resource mock")
    void createPost_shouldReturnCreatedResource() {
        String requestBody = "{\n" +
                "  \"title\": \"foo\",\n" +
                "  \"body\": \"bar\",\n" +
                "  \"userId\": 1\n" +
                "}";

        Response response = givenBaseRequest()
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .log().ifValidationFails()
                .extract()
                .response();

        int status = response.statusCode();
        assertThat(status, anyOf(is(200), is(201)));

        String title = response.jsonPath().getString("title");
        Integer userId = response.jsonPath().getInt("userId");

        assertEquals("foo", title);
        assertEquals(1, userId);
    }
}
