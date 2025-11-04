import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double totalPriceOfItem = 0.0;
        boolean moreItems;

        do {
            double priceOfItem = SafeInput.getRangedDouble(in, "Enter the price of your item ($0.50 - $10.00): ", 0.50, 10.00);
            totalPriceOfItem += priceOfItem;
            moreItems = SafeInput.getYNConfirm(in, "Do you have another item?");
        } while (moreItems);

        System.out.printf("Your total price of items is $%.2f%n", totalPriceOfItem);
        in.close();
    }
}
