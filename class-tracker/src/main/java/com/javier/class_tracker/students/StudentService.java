package com.javier.class_tracker.students;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.regex.Pattern;

@Service
public class StudentService {

    private final StudentRepository repository;
    private static final Pattern LEVEL_PATTERN = Pattern.compile("(?i)^(A1|A2|B1|B2|C1|C2)$");

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
            if (student.getCreatedAt() == null) {
            student.setCreatedAt(LocalDateTime.now());
        }
        return repository.save(student);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Student findByIdOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Transactional
    public Student patch(Long id, Student data) {
        Student existing = findByIdOrThrow(id);

        if (data.getFullName() != null)
            existing.setFullName(data.getFullName());
        if (data.getAge() != null)
            existing.setAge(data.getAge());
        if (data.getEmail() != null)
            existing.setEmail(data.getEmail());
        if (data.getTargetLevel() != null)
            existing.setTargetLevel(data.getTargetLevel());
        if (data.getInterests() != null)
            existing.setInterests(data.getInterests());
        if (data.getLearningPreferences() != null)
            existing.setLearningPreferences(data.getLearningPreferences());
        
        return existing; 
    }


    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public Page<Student> search(String q, Pageable pageable) {

        if (q == null || q.isBlank()) {
            // paginado + ordenado automáticamente por pageable
            return repository.findAll(pageable);
        }

        String normalized = q.trim();
        String[] parts = normalized.split("\\s+");

        String level = null;
        String namePart = null;

        for (String p : parts) {
            if (LEVEL_PATTERN.matcher(p).matches()) {
                level = p.toUpperCase(Locale.ROOT);
            } else {
                namePart = (namePart == null) ? p : (namePart + " " + p);
            }
        }

        boolean hasName = namePart != null && !namePart.isBlank();
        boolean hasLevel = level != null;

        if (hasName && hasLevel) {
            return repository.findByFullNameContainingIgnoreCaseAndTargetLevelIgnoreCase(namePart, level, pageable);
        }
        if (hasLevel) {
            return repository.findByTargetLevelIgnoreCase(level, pageable);
        }
        return repository.findByFullNameContainingIgnoreCase(namePart, pageable);
    }

    public Map<String, Long> studentsByCountry() {
        return repository.countStudentsByCountry()
                .stream()
                .collect(Collectors.toMap(
                        StudentRepository.CountryCount::getCountryCode,
                        cc -> cc.getTotal()
                ));
    }

    public Student getById(Long id) {
    return repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    
}
