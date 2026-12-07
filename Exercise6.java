//Create a checked custom exception. Reject ages below 18 and print the custom exception message

public class Exercise6 {
    public static void main(String[] args) {
        Takeage obj = new Takeage();
        try {
            obj.age(19);
        } catch (invalidageException e) {
            System.out.println(e.getMessage());
        }
    }

}

class invalidageException extends Exception {
    public invalidageException(String message) {
        super(message);
    }
}

class Takeage {
    public void age(int age)
            throws invalidageException {
        if (age < 18) {
            throw new invalidageException("Invalid Age");
        } else {
            System.out.println("Valid age");
        }
    }
}