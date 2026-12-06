import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter operator (+ - * / sqrt): ");
        String op = sc.next();

        if (op.equals("sqrt")) {
            System.out.println("Result: " + Math.sqrt(a));
        } else {
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();
            switch (op) {
                case "+": System.out.println("Result: " + (a + b)); break;
                case "-": System.out.println("Result: " + (a - b)); break;
                case "*": System.out.println("Result: " + (a * b)); break;
                case "/": System.out.println(b != 0 ? "Result: " + (a / b) : "Cannot divide by 0"); break;
                default: System.out.println("Invalid operator");
            }
        }
    }
}