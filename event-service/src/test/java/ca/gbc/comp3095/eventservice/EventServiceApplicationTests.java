package ca.gbc.comp3095.eventservice;

import ca.gbc.comp3095.eventservice.dto.EventRequest;
import ca.gbc.comp3095.eventservice.dto.EventResponse;
import ca.gbc.comp3095.eventservice.model.Student;
import ca.gbc.comp3095.eventservice.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EventServiceControllerIntegrationTest {

    @Container
    public static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @LocalServerPort
    int port;

    @Autowired
    private StudentRepository studentRepository;

    @DynamicPropertySource
    static void datasourceConfig(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    private EventResponse createEventInTest() {
        Student student1 = studentRepository.save(new Student(null, "John", "Doe"));
        Student student2 = studentRepository.save(new Student(null, "Jane", "Doe"));
        List<Student> students = List.of(student1, student2);

        EventRequest newEvent = new EventRequest(null,
                "Test",
                "Test Description",
                Date.valueOf(LocalDate.now()),
                "Building C",
                25,
                students
        );

        return given()
                .port(port)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(newEvent)
                .when()
                .post("/api/events")
                .then()
                .statusCode(HttpStatus.CREATED.value())
                .extract()
                .as(EventResponse.class);
    }

    @Test
    void testFindAllEvents() {
        createEventInTest();

        given()
                .port(port)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .when()
                .get("/api/events")
                .then()
                .statusCode(HttpStatus.OK.value())
                .body("$", is(notNullValue()))
                .body("size()", greaterThan(0));
    }

    @Test
    void testCreateAndGetEvent() {
        EventResponse createdEvent = createEventInTest();

        given()
                .port(port)
                .accept(MediaType.APPLICATION_JSON_VALUE)
                .when()
                .get("/api/events/{id}", createdEvent.id())
                .then()
                .statusCode(HttpStatus.OK.value())
                .body("id", equalTo(createdEvent.id().intValue()));
    }

    @Test
    void testUpdateEvent() {
        EventResponse createdEvent = createEventInTest();

        Student updatedStudent = studentRepository.save(new Student(null, "Updated", "Student"));
        List<Student> updatedStudents = List.of(updatedStudent);

        EventRequest updateRequest = new EventRequest(createdEvent.id(),
                "Updated Name",
                "Updated Desc",
                Date.valueOf(LocalDate.now().plusDays(1)),
                "Building X",
                50,
                updatedStudents
        );

        given()
                .port(port)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(updateRequest)
                .when()
                .put("/api/events/{id}", createdEvent.id())
                .then()
                .statusCode(HttpStatus.OK.value())
                .body("id", equalTo(createdEvent.id().intValue()))
                .body("name", equalTo("Updated Name"));
    }

    @Test
    void testDeleteEvent() {
        EventResponse createdEvent = createEventInTest();

        given()
                .port(port)
                .when()
                .delete("/api/events/{id}", createdEvent.id())
                .then()
                .statusCode(HttpStatus.NO_CONTENT.value());

        // Verify deletion
        given()
                .port(port)
                .when()
                .get("/api/events/{id}", createdEvent.id())
                .then()
                .statusCode(500);
    }
}
