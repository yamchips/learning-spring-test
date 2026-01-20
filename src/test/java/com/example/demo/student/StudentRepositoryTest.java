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
    void selectExistsEmail() {
        // given
        Student student = new Student(
                "harry",
                "harry@gmail.com",
                Gender.MALE
        );
        underTest.save(student);
        // when
        Boolean exists = underTest.selectExistsEmail("harry@gmail.com");
        // then
        assertThat(exists).isTrue();
    }
}