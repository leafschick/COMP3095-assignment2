CREATE TABLE students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL
);

CREATE TABLE events (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255),
    description VARCHAR(255),
    date DATE,
    location VARCHAR(255),
    capacity INT
);

CREATE TABLE event_student (
    event_id BIGINT NOT NULL,
    student_id BIGINT NOT NULL,
    PRIMARY KEY (event_id, student_id),
    CONSTRAINT fk_events FOREIGN KEY (event_id) REFERENCES events(id) ON DELETE CASCADE,
    CONSTRAINT fk_students FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);
