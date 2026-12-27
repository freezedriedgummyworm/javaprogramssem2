package javaprograms;import java.util.Scanner;

public class Consumption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter electricity consumption in units:");
        int units = sc.nextInt();
        System.out.println("Enter water consumption in litres:");
        int water = sc.nextInt();

        if (units < 100 && water < 5000)
            System.out.println("Low Consumption");
        else if ((units >= 100 && units <= 300) ||
                 (water >= 5000 && water <= 10000))
            System.out.println("Moderate Consumption");
        else
            System.out.println("High Consumption");
    }
}