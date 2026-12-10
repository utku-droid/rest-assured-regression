package com.utkuguneri.api.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Test ayarlarını config.properties dosyasından okur.
 * Aynı anahtarlar -D parametresiyle komut satırından değiştirilebilir.
 *
 * @author Utku Güneri
 */
public final class TestConfig {

    private static final Properties PROPS = load();

    private TestConfig() {
    }

    public static String baseUri() {
        return get("api.baseUri", "https://jsonplaceholder.typicode.com");
    }

    /** Bir isteğin kabul edilebilir en yüksek yanıt süresi (milisaniye). */
    public static long maxResponseTimeMs() {
        return Long.parseLong(get("api.maxResponseTimeMs", "3000"));
    }

    private static String get(String key, String defaultValue) {
        return System.getProperty(key, PROPS.getProperty(key, defaultValue));
    }

    private static Properties load() {
        Properties props = new Properties();
        try (InputStream in = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (in != null) {
                props.load(new InputStreamReader(in, StandardCharsets.UTF_8));
            }
        } catch (IOException e) {
            throw new IllegalStateException("config.properties okunamadı", e);
        }
        return props;
    }
}
