package simplecalculator;

import java.util.Scanner;

public class Simplecalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double num1, num2, result = 0;
        String op;

        System.out.print("Enter first number: ");
        num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        num2 = input.nextDouble();

        System.out.print("Enter operator (+ - * /): ");
        op = input.next();

        if (op.equals("+")) {
            result = num1 + num2;
        } else if (op.equals("-")) {
            result = num1 - num2;
        } else if (op.equals("*")) {
            result = num1 * num2;
        } else if (op.equals("/")) {
            if (num2 == 0) {
                System.out.println("Error: Division by zero");
                return;
            }
            result = num1 / num2;
        } else {
            System.out.println("Invalid operator");
            return;
        }

        System.out.println("Result: " + result);
    }

}
