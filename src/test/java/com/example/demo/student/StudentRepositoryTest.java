package com.example.demo.student;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
class StudentRepositoryTest {
    @Autowired
    private StudentRepository underTest;

    @Test
    void emailExists() {
        Student student = new Student(
                "harry",
                "harry@gmail.com",
                Gender.MALE
        );
        underTest.save(student);
        Boolean exists = underTest.selectExistsEmail("harry@gmail.com");
        assertThat(exists).isTrue();
    }

    @Test
    void emailNotExists() {
        String email = "harry@gmail.com";
        boolean expected = underTest.selectExistsEmail(email);
        assertThat(expected).isFalse();
    }
}