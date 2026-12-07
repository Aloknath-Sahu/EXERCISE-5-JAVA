//create a method that accepts a number and throws IllegalArgumentException if the number is zero or negative

public class Exercise4 {
    public static void main(String[] args) {
        Acceptno obj = new Acceptno();
        try {
            obj.num(0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}

class IllegalArgumentException extends Exception {
    public IllegalArgumentException(String message) {
        super(message);
    }
}

class Acceptno {
    // int number;

    public void num(int number)
            throws IllegalArgumentException {
        if (number == 0) {
            throw new IllegalArgumentException("The number is Zero");
        }
        if (number < 0) {
            throw new IllegalArgumentException("The number is Negative");
        } else {
            System.out.println(number);
        }
    }
}
