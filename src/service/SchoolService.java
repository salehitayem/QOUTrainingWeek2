package service;

import exception.CourseNotFoundException;
import exception.InvalidGradeException;
import exception.StudentNotFoundException;
import model.Course;
import model.Student;
import repository.CourseRepository;
import repository.StudentRepository;

import java.util.Map;

//business logic & exception handling
public class SchoolService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public SchoolService(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }


    public void addStudent(int id, String name) {
        if (studentRepository.existsById(id)) {
            System.out.println("Student with id " + id + " already exists.");
        }
        studentRepository.save(new Student(id, name));
    }

    public void addCourse(String number, String name) {
        if (courseRepository.existsByNumber(number)) {
            System.out.println("Course with number " + number + " already exists.");
        }
        courseRepository.save(new Course(number, name));
    }


    public void assignGrade(int studentId, String courseNumber, double grade)
            throws StudentNotFoundException, CourseNotFoundException, InvalidGradeException {
        if (grade <= 0 || grade > 100) {
            throw new InvalidGradeException(grade);
        }
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
        Course course = courseRepository.findByNumber(courseNumber)
                .orElseThrow(() -> new CourseNotFoundException(courseNumber));
        student.setGrade(course.getNumber(), grade);
        System.out.println("Grade set: " + student.getName() + " - " + course.getName() + " = " + grade);
    }

    public Student getStudent(int id) throws StudentNotFoundException {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Course getCourse(String number) throws CourseNotFoundException {
        return courseRepository.findByNumber(number)
                .orElseThrow(() -> new CourseNotFoundException(number));
    }

    public Map<String, Double> getStudentGrades(int studentId) throws StudentNotFoundException {
        return getStudent(studentId).getGrades();
    }

}
