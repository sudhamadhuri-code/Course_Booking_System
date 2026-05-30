package com.cbs.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cbs.dto.TeacherCreateDto;
import com.cbs.entity.Teacher;
import com.cbs.repo.TeacherRepository;

@Service
public class TeacherService {

	private final TeacherRepository teacherRepository;

	public TeacherService(TeacherRepository teacherRepository) {
		this.teacherRepository = teacherRepository;
	}

	public String createTeacher(TeacherCreateDto teacherCreateDto) {

		boolean exists = teacherRepository.existsByEmail(teacherCreateDto.getEmail());

		if (exists) {
			return "Teacher email already exists";
		}

		Teacher teacher = new Teacher();
		teacher.setEmail(teacherCreateDto.getEmail());
		teacher.setName(teacherCreateDto.getName());
		teacher.setTimezone(teacherCreateDto.getTimezone());

		teacherRepository.save(teacher);

		return "Teacher created successfully";
	}

	public List<Teacher> getAllTeachers() {

		return teacherRepository.findAll();
	}

	public Teacher getTeacherById(Long id) {

		Optional<Teacher> optionalTeacher = teacherRepository.findById(id);

		if (optionalTeacher.isPresent()) {
			return optionalTeacher.get();
		}

		return null;
	}

	public String updateTeacher(Long id, Teacher updatedTeacher) {

		Optional<Teacher> optionalTeacher = teacherRepository.findById(id);

		if (optionalTeacher.isEmpty()) {
			return "Teacher not found";
		}

		Teacher teacher = optionalTeacher.get();

		teacher.setName(updatedTeacher.getName());
		teacher.setEmail(updatedTeacher.getEmail());
		teacher.setTimezone(updatedTeacher.getTimezone());

		teacherRepository.save(teacher);

		return "Teacher updated successfully";
	}

	public String deleteTeacher(Long id) {

		Optional<Teacher> optionalTeacher = teacherRepository.findById(id);

		if (optionalTeacher.isEmpty()) {
			return "Teacher not found";
		}

		teacherRepository.deleteById(id);

		return "Teacher deleted successfully";
	}
}