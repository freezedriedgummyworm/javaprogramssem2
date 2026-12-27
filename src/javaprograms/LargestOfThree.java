package javaprograms;import java.util.*;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("Largest = " + a);
        }
        else if (b >= c)
            System.out.println("Largest = " + b);
        else
            System.out.println("Largest = " + c);

        if (a == b && b == c)
            System.out.println("All three numbers are equal");
        else if (a == b || b == c || a == c)
            System.out.println("Two numbers are equal");
        else
            System.out.println("No numbers are equal");
    }
}