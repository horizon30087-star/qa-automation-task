package com.amira.api;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class UserApiTest {

    @Test
    public void getPostTest(){

        Response response =
                given()
                        .when()
                        .get("https://jsonplaceholder.typicode.com/posts/1");

        Assert.assertEquals(
                response.statusCode(),
                200
        );

        Assert.assertNotNull(
                response.jsonPath().get("id")
        );
    }

    @Test
    public void createPostTest(){

        String body =
                """
                {
                    "title":"QA",
                    "body":"Automation",
                    "userId":1
                }
                """;

        Response response =
                given()
                        .header("Content-Type",
                                "application/json")
                        .body(body)
                        .when()
                        .post("https://jsonplaceholder.typicode.com/posts");

        Assert.assertEquals(
                response.statusCode(),
                201
        );

        Assert.assertNotNull(
                response.jsonPath().get("id")
        );
    }
}