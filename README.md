# Rest Assured API Regresyon Testleri

**Yazar:** Utku Güneri
**Ders:** Yazılım Test Mühendisliği - Proje Ödevi

[JSONPlaceholder](https://jsonplaceholder.typicode.com) örnek servisi için **Rest Assured + JUnit 5 + Maven** ile yazılmış otomatik servis (API) regresyon testi projesi.

## Teknolojiler

| Araç | Sürüm | Amaç |
|---|---|---|
| Java | 17 | Dil (record desteği) |
| Maven | 3.9+ | Derleme ve bağımlılık yönetimi |
| JUnit 5 | 5.11.3 | Test çatısı, `@Tag`, parametreli testler |
| Rest Assured | 5.5.0 | HTTP istekleri ve yanıt doğrulama |
| json-schema-validator | 5.5.0 | JSON şema doğrulaması |

## Çalıştırma

```bash
mvn clean test                      # tüm testler
mvn clean test -Dgroups=smoke       # sadece smoke testleri
mvn clean test -Dapi.maxResponseTimeMs=5000   # süre sınırını değiştir
```

Raporlar `target/surefire-reports/` altında oluşur. Gereken: JDK 17+ ve Maven.

## Ödev şartlarının karşılanması

| Şart | Nerede |
|---|---|
| Status code kontrolü | Tüm testlerde `.statusCode(...)` |
| Response body değer kontrolü | `PostsGetTest.shouldReturnPostById`, `PostsWriteTest.shouldCreatePostWithJsonBody` |
| x süre altında yanıt | `.time(withinTimeLimit(), TimeUnit.MILLISECONDS)` (varsayılan 3000 ms) |
| GET örneği | `PostsGetTest` |
| POST örneği + request body | `PostsWriteTest.shouldCreatePostWithJsonBody` (JSON gövde, `Post` nesnesi) |

## Proje yapısı

```
src/test/java/com/utkuguneri/api/
├── base/BaseApiTest.java        # ortak RequestSpecification, süre eşleyici
├── config/TestConfig.java       # config.properties + -D ile ayar okuma
├── model/Post.java              # istek/yanıt veri modeli (record)
└── tests/
    ├── PostsGetTest.java        # GET senaryoları (7 test)
    └── PostsWriteTest.java      # POST / PUT / DELETE senaryoları (4 test)
src/test/resources/
├── config.properties            # base URI ve süre sınırı
└── schemas/post-schema.json     # JSON şeması
docs/                            # sunum dosyası (.pptx)
.github/workflows/ci.yml         # GitHub Actions ile otomatik koşum
```

## Uygulanan iyi pratikler

- **Tekrarı azaltma:** ortak istek ayarları `RequestSpecification` içinde, tek yerde.
- **Yapılandırılabilirlik:** URL ve süre sınırı koddan ayrı, komut satırından değiştirilebilir.
- **Okunabilir testler:** `given / when / then` yapısı, açıklayıcı `@DisplayName` ve test adları.
- **Katmanlı doğrulama:** status code, gövde, JSON şeması, yanıt süresi.
- **Bağımsız testler:** her test kendi verisini hazırlar, birbirine bağlı değildir.
- **Etiketleme:** `smoke` ve `regression` etiketleri ile seçilerek koşturulabilir.
- **CI:** her push'ta ve her sabah GitHub Actions ile otomatik çalışır.

> Not: JSONPlaceholder yazma işlemlerini gerçekten kaydetmez, sahte olarak başarılı yanıt döner (ör. yeni kayıt için `id = 101`). Testler bu davranışa göre yazılmıştır.

## Sunum

`docs/Yapay_Zeka_Destekli_Yazilim_Test_Muhendisligi.pptx` dosyasında yapay zeka destekli yazılım test mühendisliği sunumu yer alır.
