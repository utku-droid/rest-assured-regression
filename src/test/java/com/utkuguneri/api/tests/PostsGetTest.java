package com.utkuguneri.api.tests;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.blankOrNullString;
import static org.hamcrest.Matchers.emptyOrNullString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.not;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.utkuguneri.api.base.BaseApiTest;
import com.utkuguneri.api.model.Post;
import io.restassured.http.ContentType;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * GET isteklerinin regresyon testleri.
 *
 * @author Utku Güneri
 */
@Tag("regression")
@DisplayName("GET /posts - okuma senaryoları")
class PostsGetTest extends BaseApiTest {

    @Test
    @Tag("smoke")
    @DisplayName("Id ile post getirir: status code, gövde değerleri ve yanıt süresi")
    void shouldReturnPostById() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", 1)
        .then()
                .statusCode(200)                                   // 1) status code
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))                            // 2) gövde değerleri
                .body("userId", equalTo(1))
                .body("title", not(blankOrNullString()))
                .body("body", not(emptyOrNullString()))
                .time(withinTimeLimit(), TimeUnit.MILLISECONDS);   // 3) x süre altında
    }

    @Test
    @DisplayName("Yanıt, Post nesnesine dönüştürülebilir (deserialization)")
    void shouldDeserializeResponseToPost() {
        Post post = given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", 2)
        .then()
                .statusCode(200)
                .extract().as(Post.class);

        assertEquals(2, post.id());
        assertEquals(1, post.userId());
        assertFalse(post.title().isBlank(), "title boş olmamalı");
    }

    @Test
    @DisplayName("Yanıt JSON şemasına uyar")
    void shouldMatchJsonSchema() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", 3)
        .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/post-schema.json"));
    }

    @Test
    @DisplayName("Tüm postları listeler: 100 kayıt döner")
    void shouldReturnAllPosts() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts")
        .then()
                .statusCode(200)
                .body("size()", equalTo(100))
                .body("[0].id", equalTo(1))
                .time(withinTimeLimit(), TimeUnit.MILLISECONDS);
    }

    @Test
    @DisplayName("userId query parametresi ile filtreler")
    void shouldFilterPostsByUserId() {
        given()
                .spec(requestSpec)
                .queryParam("userId", 1)
        .when()
                .get("/posts")
        .then()
                .statusCode(200)
                .body("size()", equalTo(10))
                .body("userId", everyItem(equalTo(1)));
    }

    @Test
    @DisplayName("Olmayan kayıt için 404 döner")
    void shouldReturnNotFoundForUnknownPost() {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", 9999)
        .then()
                .statusCode(404)
                .body("size()", equalTo(0));
    }

    @ParameterizedTest(name = "id={0} olan post getirilir")
    @ValueSource(ints = {1, 25, 50, 100})
    @DisplayName("Farklı id değerleri için aynı id geri döner")
    void shouldReturnRequestedIdForMultipleValues(int id) {
        given()
                .spec(requestSpec)
        .when()
                .get("/posts/{id}", id)
        .then()
                .statusCode(200)
                .body("id", equalTo(id));
    }
}
