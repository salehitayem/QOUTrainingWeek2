package app;

import exception.CourseNotFoundException;
import exception.InvalidGradeException;
import exception.StudentNotFoundException;
import model.Course;
import model.Student;
import repository.CourseRepository;
import repository.StudentRepository;
import service.SchoolService;

import java.util.Map;
import java.util.Scanner;


//ui :)
public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        SchoolService schoolService = new SchoolService(courseRepository ,studentRepository);


        // add data manual to be viewed :X
        schoolService.addStudent(1, "moh");
        schoolService.addStudent(2, "ahmad");
        schoolService.addCourse("CS50", "Intro to CS");
        schoolService.addCourse("py512", "python for data science");

        Scanner sc = new Scanner(System.in);

        // infinite loop
        while (true) {
            System.out.println("\n ya hla i5tarlak wa7deh latbalesh");
            System.out.println("1. add student");
            System.out.println("2. add course");
            System.out.println("3. assign grade");
            System.out.println("4. show students report");
            System.out.println("0. exit");
            System.out.print("choice: ");

            String choice = sc.nextLine().trim();
            //System.out.println(choice);
            if (choice.equals("0")) {
                System.out.println("goodbye!");
                break;
            }

            try {
                switch (choice) {
                    case "1" -> addStudentFlow(sc, schoolService);
                    case "2" -> addCourseFlow(sc, schoolService);
                    case "3" -> assignGradeFlow(sc, schoolService);
                    case "4" -> showReportFlow(sc, schoolService);
                    default -> System.out.println("invalid choice");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: " + e.getMessage());
                // call the custome exceptions
            } catch (StudentNotFoundException | CourseNotFoundException | InvalidGradeException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
    private static void addStudentFlow(Scanner scanner, SchoolService service) {
        System.out.print("Student id (int): ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Student name: ");
        String name = scanner.nextLine().trim();

        service.addStudent(id, name);
        System.out.println("Student added.");
    }
    private static void addCourseFlow(Scanner scanner, SchoolService service) {
        System.out.print("Course number: ");
        String code = scanner.nextLine().trim();

        System.out.print("Course title: ");
        String title = scanner.nextLine().trim();

        service.addCourse(code, title);
        System.out.println("Course added.");
    }
    private static void assignGradeFlow(Scanner scanner, SchoolService service)
            throws StudentNotFoundException, CourseNotFoundException, InvalidGradeException {

        System.out.print("Student id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Course number: ");
        String code = scanner.nextLine().trim();

        System.out.print("Grade (0–100): ");
        double grade = Double.parseDouble(scanner.nextLine().trim());

        service.assignGrade(id, code, grade);
    }
    private static void showReportFlow(Scanner scanner, SchoolService service)
            throws StudentNotFoundException {

        System.out.print("Student id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());

        Student s = service.getStudent(id);
        Map<String, Double> grades = service.getStudentGrades(id);

        System.out.println("Report for " + s.getName() + " (id " + s.getId() + "):");
        if (grades.isEmpty()) {
            System.out.println("  No grades yet.");
        } else {
            for (Map.Entry<String, Double> entry : grades.entrySet()) {
                String courseCode = entry.getKey();
                double grade = entry.getValue();
                String title;
                try {
                    Course c = service.getCourse(courseCode);
                    title = c.getName();
                } catch (CourseNotFoundException e) {
                    title = "Unknown course";
                }
                System.out.println("  " + courseCode + " - " + title + ": " + grade);
            }
        }
    }
}
