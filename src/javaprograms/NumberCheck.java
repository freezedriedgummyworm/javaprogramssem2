package javaprograms;

import java.util.*;

public class NumberCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Integer:");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("The number is zero.");
            System.out.println("zero is Even.");
        }
        else {
            if (num > 0) {
                System.out.println(num + " is +ve");
            }
            else
                System.out.println(num + " is -ve");

            if (num % 2 == 0)
                System.out.println(num + " is even");
            else
                System.out.println(num + " is odd");
        }
    }
}
