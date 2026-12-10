package com.utkuguneri.api.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import com.utkuguneri.api.base.BaseApiTest;
import com.utkuguneri.api.model.Post;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * POST / PUT / DELETE isteklerinin regresyon testleri (request body içerenler dahil).
 * JSONPlaceholder verileri gerçekten değiştirmez; yazma işlemlerini sahte olarak yanıtlar.
 *
 * @author Utku Güneri
 */
@Tag("regression")
@DisplayName("POST/PUT/DELETE /posts - yazma senaryoları")
class PostsWriteTest extends BaseApiTest {

    @Test
    @Tag("smoke")
    @DisplayName("POST: JSON request body ile yeni post oluşturur")
    void shouldCreatePostWithJsonBody() {
        Post request = new Post(null, 1, "Regresyon testi", "Rest Assured ile POST istegi");

        given()
                .spec(requestSpec)
                .body(request)                                     // request body
        .when()
                .post("/posts")
        .then()
                .statusCode(201)
                .body("id", equalTo(101))
                .body("userId", equalTo(1))
                .body("title", equalTo(request.title()))
                .body("body", equalTo(request.body()))
                .time(withinTimeLimit(), TimeUnit.MILLISECONDS);
    }

    @Test
    @DisplayName("POST: Map ile hazırlanan request body kabul edilir")
    void shouldCreatePostWithMapBody() {
        Map<String, Object> payload = Map.of("title", "foo", "body", "bar", "userId", 7);

        given()
                .spec(requestSpec)
                .body(payload)
        .when()
                .post("/posts")
        .then()
                .statusCode(201)
                .body("userId", equalTo(7))
                .body("title", equalTo("foo"));
    }

    @Test
    @DisplayName("PUT: mevcut postu günceller")
    void shouldUpdatePost() {
        Post request = new Post(1, 1, "guncel baslik", "guncel icerik");

        given()
                .spec(requestSpec)
                .body(request)
        .when()
                .put("/posts/{id}", 1)
        .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("guncel baslik"))
                .time(withinTimeLimit(), TimeUnit.MILLISECONDS);
    }

    @Test
    @DisplayName("DELETE: postu siler")
    void shouldDeletePost() {
        given()
                .spec(requestSpec)
        .when()
                .delete("/posts/{id}", 1)
        .then()
                .statusCode(200)
                .time(withinTimeLimit(), TimeUnit.MILLISECONDS);
    }
}
