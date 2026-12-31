
import java.util.Scanner;

public class BasicCalculator {

    // Addition
    public static double add(double a, double b) {
        return a + b;
    }

    // Subtraction
    public static double subtract(double a, double b) {
        return a - b;
    }

    // Multiplication
    public static double multiply(double a, double b) {
        return a * b;
    }

    // Division
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("===== BASIC CALCULATOR =====");

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            double result;

            switch (operator) {

                case '+':
                    result = add(num1, num2);
                    break;

                case '-':
                    result = subtract(num1, num2);
                    break;

                case '*':
                    result = multiply(num1, num2);
                    break;

                case '/':
                    result = divide(num1, num2);
                    break;

                default:
                    System.out.println("Invalid operator!");
                    return;
            }

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (java.util.InputMismatchException e) {
            System.out.println("Error: Please enter valid numbers!");

        } finally {
            sc.close();
        }
    }
}
