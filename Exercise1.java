//Accept a string and convert it to an integer. Handle invalid numeric input.

public class Exercise1 {
    public static void main(String[] args) {
        String str = "1234";
        try {
            int number = Integer.parseInt(str);
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numeric input.");
        }
        
    }
}
