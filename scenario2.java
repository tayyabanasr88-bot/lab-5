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
        return totalPrice * 0.8; // 20% discount
    }
}

class RegularDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalPrice) {
        return totalPrice * 0.9; // 10% discount
    }
}

class GuestDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalPrice) {
        return totalPrice * 1.0; // No discount
    }
}

// ShoppingCart class
class ShoppingCart {
    private List<Double> prices;
    private DiscountStrategy discountStrategy;

    public ShoppingCart(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
        this.prices = new ArrayList<>();
    }

    public void addItem(double price) {
        prices.add(price);
    }

    private double calculateSubTotal() {
        double subTotal = 0;
        for (double price : prices) {
            subTotal += price;
        }
        return subTotal;
    }

    public double calculateTotalPrice() {
        double subTotal = calculateSubTotal();
        return discountStrategy.applyDiscount(subTotal);
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Create a shopping cart with premium discount
        ShoppingCart premiumCart = new ShoppingCart(new PremiumDiscount());
        premiumCart.addItem(100);
        premiumCart.addItem(200);
        System.out.println("Premium total price: " + premiumCart.calculateTotalPrice());

        // Create a shopping cart with regular discount
        ShoppingCart regularCart = new ShoppingCart(new RegularDiscount());
        regularCart.addItem(100);
        regularCart.addItem(200);
        System.out.println("Regular total price: " + regularCart.calculateTotalPrice());

        // Create a shopping cart with guest discount
        ShoppingCart guestCart = new ShoppingCart(new GuestDiscount());
        guestCart.addItem(100);
        guestCart.addItem(200);
        System.out.println("Guest total price: " + guestCart.calculateTotalPrice());
    }
}
