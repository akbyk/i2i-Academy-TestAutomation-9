package com.akbyk;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    @DisplayName("GET single post returns 200 and correct payload")
    void testGetPost() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .time(lessThan(2000L))                 // response time boundary assertion
                .body("id", equalTo(1))
                .body("userId", notNullValue())
                .body("title", notNullValue());
    }

    @Test
    @DisplayName("GET non-existent post returns 404")
    void testGetPostNotFound() {
        given()
                .when()
                .get("/posts/99999")
                .then()
                .statusCode(404);
    }

    @Test
    @DisplayName("POST creates a new post and returns 201")
    void testCreatePost() {
        String requestBody = """
            {
                "title": "QA Automation",
                "body": "Testing REST Assured POST request",
                "userId": 1
            }
            """;

        Response response =
                given()
                        .contentType("application/json")
                        .body(requestBody)
                        .when()
                        .post("/posts");

        response.then()
                .statusCode(201)
                .time(lessThan(2000L))
                .body("title", equalTo("QA Automation"))
                .body("body", equalTo("Testing REST Assured POST request"))
                .body("userId", equalTo(1))
                .body("id", notNullValue());
    }
}