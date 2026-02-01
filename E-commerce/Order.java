package e.commerce;

public class Order {

    private int customerId;
    private int orderId;
    private product products[];
    private float totalPrice;

    Order(int orderId, Cart cart) {

        this.customerId = cart.getCustomerId();
        this.orderId = Math.abs(orderId);
        this.totalPrice = Math.abs(cart.calculatePrice());
        this.products = cart.getProduct();
        int nProducts = cart.getNProducts();

    }

    public void setOrderId(int orderId) {
        this.orderId = Math.abs(orderId);
    }

    public int getOrderId() {
        return orderId;
    }

    public void printOrderInfo() {
        System.out.println("Here's your order's summary:");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Products: ");
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].getName() + " - $" + products[i].getPrice());
        }
        System.out.println("Total price: $" + totalPrice);
    }
}
