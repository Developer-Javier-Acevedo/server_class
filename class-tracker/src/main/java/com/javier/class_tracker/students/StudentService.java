package com.javier.class_tracker.students;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
        // Opción A: el backend asigna la fecha
        if (student.getCreatedAt() == null) {
            student.setCreatedAt(LocalDateTime.now());
        }
        return repository.save(student);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Map<String, Long> studentsByCountry() {
        return repository.countStudentsByCountry()
                .stream()
                .collect(Collectors.toMap(
                        StudentRepository.CountryCount::getCountryCode,
                        cc -> cc.getTotal()
                ));
    }
    
    
}
