package exception;

public class CourseNotFoundException extends Exception {
    public CourseNotFoundException(String courseNumber) {
        super("Course with number " + courseNumber + " not found.");
    }
}
