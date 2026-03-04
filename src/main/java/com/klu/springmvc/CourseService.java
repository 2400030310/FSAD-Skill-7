package com.klu.springmvc;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private List<Course> courseList = new ArrayList<>();

    public Course addCourse(Course course) {
        courseList.add(course);
        return course;
    }

    public List<Course> getAllCourses() {
        return courseList;
    }

    public Course getCourseById(int id) {
        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                return c;
            }
        }
        return null;
    }

    public Course updateCourse(int id, Course newCourse) {
        Course existing = getCourseById(id);
        if (existing != null) {
            existing.setTitle(newCourse.getTitle());
            existing.setDuration(newCourse.getDuration());
            existing.setFee(newCourse.getFee());
        }
        return existing;
    }

    public boolean deleteCourse(int id) {
        Course c = getCourseById(id);
        if (c != null) {
            courseList.remove(c);
            return true;
        }
        return false;
    }

    public List<Course> searchByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (Course c : courseList) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                result.add(c);
            }
        }
        return result;
    }
}
