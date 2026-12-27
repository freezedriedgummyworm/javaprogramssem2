package javaprograms;import java.util.*;

public class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account balance:");
        int balance = sc.nextInt();
        System.out.println("Enter withdrawal amount:");
        int amount = sc.nextInt();

        if (amount > 0) {
            if (amount % 100 == 0) {
                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("Remaining balance=" + balance);
                }
                else {
                    System.out.println("Insufficient balance");
                }
            }
            else {
                System.out.println("Amount must be a multiple of 100");
            }
        }
        else
            System.out.println("Amount must be greater than zero");
    }
}