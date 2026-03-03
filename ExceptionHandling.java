import java.util.Scanner;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter First Number:");
            int a = sc.nextInt();

            System.out.println("Enter Second Number:");
            int b = sc.nextInt();

            int result = a / b;

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Division by Zero not allowed!");

        } catch (Exception e) {
            System.out.println("Invalid Input!");

        } finally {
            System.out.println("Program Completed.");
        }

        sc.close();
    }
}