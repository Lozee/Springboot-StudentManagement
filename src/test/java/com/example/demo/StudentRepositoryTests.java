package com.example.demo;

import com.example.demo.Student;
import com.example.demo.StudentRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTests {

    @Autowired
    private StudentRepository repository;

    @Test
    void testSaveStudent() {
        Student student = new Student("Alice", 20);
        repository.save(student);
        assertThat(repository.findAll()).isNotEmpty();
    }
}
