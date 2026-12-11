
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SIMPLE CALCULATOR =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        try {

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            double result;

            switch (choice) {

                case 1:
                    result = num1 + num2;
                    System.out.println("Addition = " + result);
                    break;

                case 2:
                    result = num1 - num2;
                    System.out.println("Subtraction = " + result);
                    break;

                case 3:
                    result = num1 * num2;
                    System.out.println("Multiplication = " + result);
                    break;

                case 4:
                    if (num2 == 0) {
                        throw new ArithmeticException(
                            "Cannot divide by zero!"
                        );
                    }

                    result = num1 / num2;
                    System.out.println("Division = " + result);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter numbers.");

        }
        sc.close();
    }
}
