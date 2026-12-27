package javaprograms;import java.util.*;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter Second number:");
        int b = sc.nextInt();
        System.out.println("choose an operation: 1(+), 2(-), 3(*), 4(/), 5(%)");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Result = " + (a + b)); break;
            case 2:
                System.out.println("Result = " + (a - b)); break;
            case 3:
                System.out.println("Result = " + (a * b)); break;
            case 4:
                if (b == 0) {
                    System.out.println("number 1 cannot be divided by zero"); break;
                }
                else {
                    System.out.println("Result = " + (a / b));
                    break;
                }
            case 5:
                if (b == 0) {
                    System.out.println("Number 1 cannot be divided by zero"); break;
                }
                else {
                    System.out.println("Result = " + (a % b));
                    break;
                }
            default:
                System.out.println("Invalid choice");
        }
    }
}