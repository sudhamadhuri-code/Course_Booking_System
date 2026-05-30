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

import com.cbs.dto.CourseResponse;
import com.cbs.dto.CreateCourseRequest;
import com.cbs.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

	@Autowired
	private CourseService courseService;

	@PostMapping
	public String createCourse(@RequestBody CreateCourseRequest request) {

		return courseService.createCourse(request);
	}

	@GetMapping
	public List<CourseResponse> getAllCourses() {

		return courseService.getAllCourses();
	}

	@GetMapping("/{id}")
	public CourseResponse getCourseById(@PathVariable Long id) {

		return courseService.getCourseById(id);
	}

	@PutMapping("/{id}")
	public String updateCourse(@PathVariable Long id, @RequestBody CreateCourseRequest request) {

		return courseService.updateCourse(id, request);
	}

}