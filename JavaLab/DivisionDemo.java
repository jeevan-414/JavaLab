import java.util.Scanner;

class DivisionByZeroException extends Exception {
    DivisionByZeroException(String message) {
        super(message);
    }
}

public class DivisionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numerator: ");
        int numerator = sc.nextInt();
        System.out.print("Enter denominator: ");
        int denominator = sc.nextInt();

        try {
            if (denominator == 0) {
                throw new DivisionByZeroException(
                    "Division by zero is not allowed.");
            }
            int result = numerator / denominator;
            System.out.println("Result: " + result);
        } catch (DivisionByZeroException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed.");
            sc.close();
        }
    }
}
