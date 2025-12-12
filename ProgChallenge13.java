import java.util.Scanner;

public class ProgChallenge13 {
    public static void main(String[] args) {
        final double TAX_RATE = 0.0675;  // Example tax rate
        final double TIP_RATE = 0.20;    // Example tip rate

        Scanner input = new Scanner(System.in);
        System.out.print("Enter meal amount: $");
        double meal = input.nextDouble();

        double tax = meal * TAX_RATE;
        double tip = meal * TIP_RATE;
        double total = meal + tax + tip;

        System.out.printf("The tax is: $%.2f\n", tax);
        System.out.printf("The tip is: $%.2f\n", tip);
        System.out.printf("The meal cost with tax and tip is: $%.2f\n", total);
    }
}
