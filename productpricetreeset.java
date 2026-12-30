import java.util.*;

public class productpricetreeset {
    public static void main(String[] args) {
        TreeSet<Double> prices = new TreeSet<>();
        prices.add(450.50);
        prices.add(120.00);
        prices.add(999.99);
        prices.add(250.75);
        prices.add(50.00);
        prices.add(700.00);
        System.out.println("Prices in Ascending Order:");
        System.out.println(prices);
        System.out.println("\nPrices in Descending Order:");
        System.out.println(prices.descendingSet());
        System.out.println("\nSmallest Price: " + prices.first());
        System.out.println("Largest Price: " + prices.last());
    }
}
