package exception;


// costume exception inherit from exception class
public class StudentNotFoundException extends Exception {

    public StudentNotFoundException(int id) {
        super("student with id " + id + " not");
    }
}
