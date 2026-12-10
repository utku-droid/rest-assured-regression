package com.utkuguneri.api.base;

import static org.hamcrest.Matchers.lessThan;

import com.utkuguneri.api.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.EncoderConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matcher;
import org.junit.jupiter.api.BeforeAll;

/**
 * Tüm API testlerinin ortak tabanı: ortak istek ayarları (base URI, JSON başlıkları)
 * burada bir kez tanımlanır, testlerde tekrar edilmez.
 *
 * @author Utku Güneri
 */
public abstract class BaseApiTest {

    protected static RequestSpecification requestSpec;

    @BeforeAll
    protected static void configureRestAssured() {
        // Sadece doğrulama başarısız olursa istek/yanıtı konsola yazar.
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(TestConfig.baseUri())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .setConfig(RestAssuredConfig.config().encoderConfig(
                        EncoderConfig.encoderConfig().defaultContentCharset("UTF-8")))
                .build();
    }

    /** "x süre altında yanıt dönmeli" kontrolü için ortak Hamcrest eşleyici. */
    protected static Matcher<Long> withinTimeLimit() {
        return lessThan(TestConfig.maxResponseTimeMs());
    }
}
