package exception;

public class InvalidGradeException extends Exception {
    public InvalidGradeException(double grade)  {
        super("invalid grade " + grade + ". grade must be between 0 and 100");
    }
}
