package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {
        InputValidator.requireNonBlank(courseName, "Course name");
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration must be greater than 0 weeks.");
        }
        String safeDescription = description == null ? "" : description.trim();
        Course course = new Course(IdGenerator.getNextCourseId(),
                courseName.trim(), safeDescription, durationInWeeks);
        courses.add(course);
        return course;
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course", id);
    }

    public List<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public void setCourseActive(int id, boolean active) throws EntityNotFoundException {
        findCourseById(id).setActive(active);
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        setCourseActive(id, true);
    }

    public void deactivateCourse(int id) throws EntityNotFoundException {
        setCourseActive(id, false);
    }
}
