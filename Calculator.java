import java.util.Scanner;
public class Calculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== SIMPLE CALCULATOR=====");
        System.out.println("Enter first number:");
        double num1 =sc.nextDouble();
        System.out.println("enter second number");
        double num2=sc.nextDouble();
        System.out.println("\nChoose an operator");
        System.out.println("+ addition");    
        System.out.println("_ substration");
        System.out.println("* multiplication");
        System.out.println("/ division");
        System.out.println("enter operator:");
        char operator=sc.next().charAt(0);
    switch (operator) {
            case'+':
                System.out.println("Result = " + (num1 + num2));
                break;

            case '-':
                System.out.println("Result = " + (num1 - num2));
                break;

            case '*':
                System.out.println("Result = " + (num1 * num2));
                break;

            case '/':
                if (num2 != 0) {
                    System.out.println("Result = " + (num1 / num2));
                } else {
                    System.out.println("Cannot divide by zero!");
                }
                break;
                default:
                    System.out.println("invalid operator!");
            }
            sc.close();
        }}