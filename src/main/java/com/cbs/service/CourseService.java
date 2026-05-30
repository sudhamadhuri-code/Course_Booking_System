package com.cbs.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cbs.dto.CourseResponse;
import com.cbs.dto.CreateCourseRequest;
import com.cbs.entity.Course;
import com.cbs.repo.CourseRepository;

@Service
public class CourseService {

	private final CourseRepository courseRepository;

	public CourseService(CourseRepository courseRepository) {
		this.courseRepository = courseRepository;
	}

	public String createCourse(CreateCourseRequest request) {

		Course course = new Course();

		course.setTitle(request.getTitle());

		course.setDescription(request.getDescription());

		courseRepository.save(course);

		return "Course created successfully";
	}

	public List<CourseResponse> getAllCourses() {

		List<Course> courses = courseRepository.findAll();

		List<CourseResponse> response = new ArrayList<>();

		for (Course course : courses) {

			CourseResponse courseResponse = new CourseResponse();

			courseResponse.setId(course.getId());

			courseResponse.setTitle(course.getTitle());

			courseResponse.setDescription(course.getDescription());

			response.add(courseResponse);
		}

		return response;
	}

	public CourseResponse getCourseById(Long id) {

		Optional<Course> optionalCourse = courseRepository.findById(id);

		if (optionalCourse.isEmpty()) {
			return null;
		}

		Course course = optionalCourse.get();

		CourseResponse response = new CourseResponse();

		response.setId(course.getId());

		response.setTitle(course.getTitle());

		response.setDescription(course.getDescription());

		return response;
	}

	public String updateCourse(Long id, CreateCourseRequest request) {

		Optional<Course> optionalCourse = courseRepository.findById(id);

		if (optionalCourse.isEmpty()) {
			return "Course not found";
		}

		Course course = optionalCourse.get();

		course.setTitle(request.getTitle());

		course.setDescription(request.getDescription());

		courseRepository.save(course);

		return "Course updated successfully";
	}

	
}