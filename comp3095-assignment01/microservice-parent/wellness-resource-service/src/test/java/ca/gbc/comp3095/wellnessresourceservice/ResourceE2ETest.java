package ca.gbc.comp3095.assignment;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.context.ActiveProfiles;   // <--- make sure this import exists
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import java.util.List;

import static io.restassured.RestAssured.given;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")   // <--- run app with "test" profile
class ResourceE2ETest {

    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>(DockerImageName.parse("postgres:16-alpine"))
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    @LocalServerPort
    int port;

    @DynamicPropertySource
    static void testProps(DynamicPropertyRegistry r) {
        // Use simple in-memory cache in tests, not Redis
        r.add("spring.cache.type", () -> "simple");
        // Let Hibernate manage schema for test DB
        r.add("spring.jpa.hibernate.ddl-auto", () -> "update");
    }

    static {
        postgres.start();
    }

    @BeforeEach
    void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
        purgeAll(); // isolation between tests
    }

    // ---------- Helpers ----------
    private String body(String title, String desc, String category, String url) {
        return """
               {
                 "title": "%s",
                 "description": "%s",
                 "category": "%s",
                 "url": "%s"
               }
               """.formatted(title, desc, category, url);
    }

    private Long create(String title, String desc, String category, String url) {
        return given()
                .contentType(ContentType.JSON)
                .body(body(title, desc, category, url))
                .when()
                .post("/api/resources")
                .then()
                .statusCode(HttpStatus.CREATED.value())
                .extract().jsonPath().getLong("resourceId");
    }

    private void purgeAll() {
        List<Integer> ids = given()
                .when().get("/api/resources")
                .then().statusCode(HttpStatus.OK.value())
                .extract().jsonPath().getList("resourceId", Integer.class);

        if (ids != null) {
            for (Integer id : ids) {
                given().when().delete("/api/resources/{id}", id)
                        .then()
                        .statusCode(Matchers.anyOf(
                                Matchers.is(HttpStatus.NO_CONTENT.value()),
                                Matchers.is(HttpStatus.NOT_FOUND.value())
                        ));
            }
        }
    }

    // ---------- Tests ----------
    @Test
    void fullCrud_plusFilters_endToEnd() {
        Long id1 = create("Mindfulness Basics", "Intro", "mindfulness", "https://example.org/mind");
        Long id2 = create("Good2Talk", "24/7 support", "counseling", "https://good2talk.ca");

        given().when().get("/api/resources")
                .then().statusCode(HttpStatus.OK.value())
                .body("size()", Matchers.equalTo(2));

        given().when().get("/api/resources/{id}", id1)
                .then().statusCode(HttpStatus.OK.value())
                .body("resourceId", Matchers.equalTo(id1.intValue()))
                .body("title", Matchers.equalTo("Mindfulness Basics"))
                .body("category", Matchers.equalTo("mindfulness"))
                .body("url", Matchers.equalTo("https://example.org/mind"));

        given().when().get("/api/resources/search?q={q}", "mind")
                .then().statusCode(HttpStatus.OK.value())
                .body("title", Matchers.hasItem("Mindfulness Basics"));

        given().contentType(ContentType.JSON)
                .body(body("Updated Title", "Updated Desc", "counseling", "https://updated.example"))
                .when().put("/api/resources/{id}", id1)
                .then().statusCode(HttpStatus.OK.value())
                .body("title", Matchers.equalTo("Updated Title"))
                .body("category", Matchers.equalTo("counseling"))
                .body("url", Matchers.equalTo("https://updated.example"));

        given().when().get("/api/resources/category/{category}", "COUNSELING")
                .then().statusCode(HttpStatus.OK.value())
                .body("size()", Matchers.greaterThanOrEqualTo(2))
                .body("title", Matchers.hasItems("Updated Title", "Good2Talk"));

        given().when().delete("/api/resources/{id}", id2)
                .then().statusCode(HttpStatus.NO_CONTENT.value());

        given().when().get("/api/resources")
                .then().statusCode(HttpStatus.OK.value())
                .body("size()", Matchers.equalTo(1));
    }

    @Test
    void get_unknownId_returns404() {
        given().when().get("/api/resources/{id}", 999_999L)
                .then().statusCode(HttpStatus.NOT_FOUND.value());
    }

    @Test
    void create_invalidPayload_returns400() {
        given().contentType(ContentType.JSON)
                .body("""
                      {
                        "title": "",
                        "description": "d",
                        "category": "counseling",
                        "url": "not-a-url"
                      }
                      """)
                .when().post("/api/resources")
                .then().statusCode(HttpStatus.BAD_REQUEST.value());
    }

    @Test
    void delete_thenGet_returns404() {
        Long id = create("T", "D", "mindfulness", "https://ex.org");
        given().when().delete("/api/resources/{id}", id)
                .then().statusCode(HttpStatus.NO_CONTENT.value());
        given().when().get("/api/resources/{id}", id)
                .then().statusCode(HttpStatus.NOT_FOUND.value());
    }

    @Test
    void search_matches_description_too() {
        Long id = create("Unrelated Title", "Breathing mind exercise", "mindfulness", "https://ex.org/m");
        given().when().get("/api/resources/search?q={q}", "mind")
                .then().statusCode(HttpStatus.OK.value())
                .body("resourceId", Matchers.hasItem(id.intValue()));
    }
}
