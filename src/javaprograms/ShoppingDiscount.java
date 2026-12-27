package javaprograms;import java.util.*;

public class ShoppingDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter purchase amt:");
        double amount = sc.nextDouble();
        int percent;

        if (amount < 1000)
            percent = 0;
        else if (amount < 5000)
            percent = 5;
        else if (amount < 10000)
            percent = 10;
        else
            percent = 15;

        double discount = amount * percent / 100;
        double finalAmount = amount - discount;

        System.out.println("Original amount = Rs." + amount);
        System.out.println("Discount percentage = " + percent + "%");
        System.out.println("Discount amount = Rs." + discount);
        System.out.println("Final amount = Rs." + finalAmount);
    }
}