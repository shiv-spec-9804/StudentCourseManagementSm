package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.List;

public class CourseService {

    private CourseRepository repository = new CourseRepository();

    public void addCourse(String name, String description, int duration) {
        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, name, description, duration);
        repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Course getCourseById(int id) {
        Course course = repository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course not found with id: " + id);
        }
        return course;
    }

    public void deactivateCourse(int id) {
        Course course = getCourseById(id);
        course.setStatus(CourseStatus.INACTIVE);
    }
}
