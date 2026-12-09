//Create a custom InvalidMarksException. Accept marks from 0 to 100; reject values outside the range and display a clear message.

public class Exercise10 {
    public static void main(String[] args) {
        Marks marksValidator = new Marks();
        try {
            marksValidator.validateMarks(98); 
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

class Marks {
    public void validateMarks(int marks) throws InvalidMarksException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks: " + marks + ". Marks should be between 0 and 100.");
        } else {
            System.out.println("Valid marks: " + marks);
        }
    }
}
