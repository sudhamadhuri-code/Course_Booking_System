package com.cbs.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cbs.entity.Teacher;

public interface TeacherRepository
        extends JpaRepository<Teacher, Long> {

    boolean existsByEmail(String email);
}