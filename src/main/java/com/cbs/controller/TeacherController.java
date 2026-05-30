package com.cbs.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cbs.dto.OfferingWithSessionsResponse;
import com.cbs.dto.TeacherCreateDto;
import com.cbs.entity.Teacher;
import com.cbs.service.OfferingService;
import com.cbs.service.TeacherService;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

	@Autowired
	private TeacherService teacherService;

	@Autowired
	private OfferingService offeringService;
	
	

	public TeacherController(TeacherService teacherService) {
		this.teacherService = teacherService;
	}

	@PostMapping
	public String createTeacher(@RequestBody TeacherCreateDto teacher) {
		return teacherService.createTeacher(teacher);
	}

	@GetMapping
	public List<Teacher> getAllTeachers() {
		return teacherService.getAllTeachers();
	}

	@GetMapping("/{id}")
	public Teacher getTeacherById(@PathVariable Long id) {
		return teacherService.getTeacherById(id);
	}

	@PutMapping("/{id}")
	public String updateTeacher(@PathVariable Long id, @RequestBody Teacher teacher) {
		return teacherService.updateTeacher(id, teacher);
	}


	
	
	@GetMapping("/{teacherId}/offerings")
	public List<OfferingWithSessionsResponse> getTeacherOfferings(@PathVariable Long teacherId) {

		return offeringService.getTeacherOfferings(teacherId);
	}
}