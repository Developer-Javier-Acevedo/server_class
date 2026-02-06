package com.javier.class_tracker.students;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface  StudentRepository extends JpaRepository<Student, Long> {

    interface CountryCount {
        String getCountryCode();
        long getTotal();
    }

    @Query("""
        select s.countryCode as countryCode, count(s) as total
        from Student s
        group by s.countryCode
    """)
    List<CountryCount> countStudentsByCountry();
    List<Student> findByCountryCode(String code);
    List<Student> findByCountryCodeAndTimezone(String code, String tz);
    Optional<Student> findByEmail(String email);


    Page<Student> findByFullNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Student> findByTargetLevelIgnoreCase(String level, Pageable pageable);
    Page<Student> findByFullNameContainingIgnoreCaseAndTargetLevelIgnoreCase(String name, String level, Pageable pageable);

    @Query("""
        select s from Student s
        where lower(s.fullName) like lower(concat('%', :q, '%'))
           or lower(s.targetLevel) = lower(:q)
    """)
    List<Student> smartSearch(@Param("q") String q);

}
