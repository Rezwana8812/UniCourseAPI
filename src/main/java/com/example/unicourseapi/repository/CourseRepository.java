package com.example.unicourseapi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.unicourseapi.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTitle(String title);

}