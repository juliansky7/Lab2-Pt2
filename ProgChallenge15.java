import java.util.Scanner;

public class ProgChallenge15 {
    public static void main(String[] args) {
        final double COMMISSION_RATE = 0.02; // Example commission rate

        Scanner input = new Scanner(System.in);

        System.out.print("Enter price per share: ");
        double pricePerShare = input.nextDouble();

        System.out.print("Enter number of shares: ");
        int numShares = input.nextInt();

        double stockCost = pricePerShare * numShares;
        double commission = stockCost * COMMISSION_RATE;
        double totalPaid = stockCost + commission;

        System.out.println("Commission amount: $" + commission);
        System.out.println("Total paid (stock + commission): $" + totalPaid);
    }
}
