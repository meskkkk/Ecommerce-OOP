package e.commerce;

public class ClothingProduct extends product {

    private String size;
    private String fabric;

    ClothingProduct(int productId, String name, float price, String size, String fabric) {
        super(productId, name, price);
        this.size = size;
        this.fabric = fabric;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setFabric(String fabric) {
        this.fabric = fabric;
    }

    public String getFabric() {
        return fabric;
    }
}











/*   System.out.println("How many products you like to remove from your cart?");
        int delete = s.nextInt();
        if (delete <= nProducts) {
            for (int i = 0; i < delete; i++) {
                System.out.println("Which product would you like to remove? 1- Smartphone 2- T-Shirt 3- OOP");
                int choice = s.nextInt();
                if (choice == 1) {
                    cart.removeProduct(ep, products);
                } else if (choice == 2) {
                    cart.removeProduct(cp, products);
                } else if (choice == 3) {
                    cart.removeProduct(bp, products);
                } else {
                    System.out.println("Invalid choice! Please enter 1,2 or 3");
                    i--;
                }
            }
        }
        else{
            System.out.println("invalid input");
        }
        products = cart.getProduct();
 */
