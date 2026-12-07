//Accept two integers and display their quotient. Handle division by zero and show a user-friendly message.

public class Exercise7 {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 0;

        try {
            int result = num1 / num2;
            System.out.println("The quotient is: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("Cleanup: Program execution completed.");
        }
    }
    
}
