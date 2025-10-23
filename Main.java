import java.util.ArrayList;
import java.util.List;

// DiscountStrategy interface
interface DiscountStrategy {
    double applyDiscount(double totalPrice);
}

// Concrete discount classes
class PremiumDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalPrice) {
        System.out.println("Applying premium discount of 20%");
        return totalPrice * 0.8;
    }
}

class RegularDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalPrice) {
        System.out.println("Applying regular discount of 10%");
        return totalPrice * 0.9;
    }
}

class GuestDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalPrice) {
        System.out.println("No discount for guest");
        return totalPrice * 1.0;
    }
}

// ShoppingCart class
class ShoppingCart {
    private List<Double> itemPrices;
    private DiscountStrategy discountStrategy;

    public ShoppingCart(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
        this.itemPrices = new ArrayList<>();
    }

    public void addItem(double price) {
        itemPrices.add(price);
    }

    private double calculateSubTotal() {
        double subTotal = 0;
        for (double price : itemPrices) {
            subTotal += price;
        }
        return subTotal;
    }

    public double calculateTotalPrice() {
        double subTotal = calculateSubTotal();
        System.out.println("Sub-total: " + subTotal);
        double totalPrice = discountStrategy.applyDiscount(subTotal);
        System.out.println("Total price after discount: " + totalPrice);
        return totalPrice;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Create a shopping cart with premium discount
        ShoppingCart premiumCart = new ShoppingCart(new PremiumDiscount());
        premiumCart.addItem(100);
        premiumCart.addItem(200);
        premiumCart.calculateTotalPrice();

        // Create a shopping cart with regular discount
        ShoppingCart regularCart = new ShoppingCart(new RegularDiscount());
        regularCart.addItem(100);
        regularCart.addItem(200);
        regularCart.calculateTotalPrice();

        // Create a shopping cart with guest discount
        ShoppingCart guestCart = new ShoppingCart(new GuestDiscount());
        guestCart.addItem(100);
        guestCart.addItem(200);
        guestCart.calculateTotalPrice();
    }
}

