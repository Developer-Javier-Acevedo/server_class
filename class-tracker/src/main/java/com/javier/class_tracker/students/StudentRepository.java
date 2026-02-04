package com.javier.class_tracker.students;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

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

}
