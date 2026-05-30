package com.cbs.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cbs.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}