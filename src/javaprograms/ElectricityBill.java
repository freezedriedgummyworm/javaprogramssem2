package javaprograms;import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter units consumed:");
        int units = sc.nextInt();
        int bill;

        if (units <= 100)
            bill = units * 2;
        else if (units <= 200)
            bill = 200 + (units - 100) * 3;
        else if (units <= 300)
            bill = 500 + (units - 200) * 5;
        else
            bill = 1000 + (units - 300) * 7;

        System.out.println("Bill = Rs. " + bill);
    }
}