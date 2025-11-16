package repository;

import model.Course;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CourseRepository {

    private final Map<String, Course> courses = new HashMap<>();

    public void save(Course course) {
        courses.put(course.getNumber(), course);
    }

    public Optional<Course> findByNumber(String number) {
        return Optional.ofNullable(courses.get(number));
    }

    public boolean existsByNumber(String number) {
        return courses.containsKey(number);
    }

    public Collection<Course> findAll() {
        return courses.values();
    }
}
