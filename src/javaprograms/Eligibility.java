package javaprograms;import java.util.*;

public class Eligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter age:");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("eligible to vote and Apply for driving license");
        }
        else
            System.out.println("Not Eligible to vote or Apply for driving license");

        if (age >= 60) {
            System.out.println("Senior citizen");
        }
        else
            System.out.println("Not a senior citizen");
    }
}