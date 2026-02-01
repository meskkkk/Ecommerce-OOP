package e.commerce;

import java.util.Scanner;

public class ECommerceSystem {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ElectronicProduct ep = new ElectronicProduct(1, "smartphone", 599.9f, "Samsung", 1);
        ClothingProduct cp = new ClothingProduct(2, "T-shirt", 19.99f, "Medium", "Cotton");
        BookProduct bp = new BookProduct(3, "OOP", 39.99f, "O’Reilly", "X Publications");
        System.out.println("Welcome to the E-Commerce System!");
        System.out.println("Please enter your id");
        int customerId = s.nextInt();
        s.nextLine();
        System.out.println("Please enter your name");
        String name = s.nextLine();
        System.out.println("Please enter your address");
        String address = s.nextLine();
        Customer customer = new Customer(customerId, name, address);
        System.out.println("How many products you want to add to your cart?");
        int nProducts = s.nextInt();
        Cart cart = new Cart(customerId, nProducts, customer);
        for (int i = 0; i < nProducts; i++) {
            System.out.println("Which product would you like to add? 1- Smartphone 2- T-Shirt 3- OOP");
            int choice = s.nextInt();
            switch (choice) {
                case 1:
                    cart.addProduct(ep);
                    break;
                case 2:
                    cart.addProduct(cp);
                    break;
                case 3:
                    cart.addProduct(bp);
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1,2 or 3");
                    i--;
                    break;
            }

        }
        product[] products = cart.getProduct();
        /*    System.out.println("Do you want to delete any product from your cart? 1-Yes 2-No");
        int choice = s.nextInt();
        boolean flag = true;
        while (flag == true) {
            if (choice == 1) {
                System.out.println("Which product would you like to remove? 1- Smartphone 2- T-Shirt 3- OOP");
                int choice1 = s.nextInt();
                switch (choice1) {
                    case 1:
                        if (cart.isProductInArray(products, ep)) {
                            cart.removeProduct(ep, products);
                            flag = false;
                        } else {
                            System.out.println("Product is not in the cart");

                        }
                        break;
                    case 2:
                        if (cart.isProductInArray(products, cp)) {
                            cart.removeProduct(cp, products);
                            flag = false;
                        } else {
                            System.out.println("Product is not in the cart");

                        }
                        break;
                    case 3:
                        if (cart.isProductInArray(products, bp)) {
                            cart.removeProduct(bp, products);
                            flag = false;
                        } else {
                            System.out.println("Product is not in the cart");

                        }
                        break;
                    default:
                        System.out.println("Invalid choice! Please enter 1,2 or 3");

                        break;
                }
            } else if (choice == 2) {
                break;

            } else {
                System.out.println("invalid input");

            }
         */

        System.out.println("Your total is $" + cart.calculatePrice() + ". Would you like to place the order? 1- Yes 2- No");
        int flag1 = s.nextInt();
        while (flag1 != 1 || flag1 != 2) {
            if (flag1 == 1) {
                Order order = cart.placeOrder(1, cart);
                order.printOrderInfo();
                break;
            } else if (flag1 == 2) {
                System.out.println("Waiting for your order!");
                break;
            } else {
                System.out.println("Invalid choice! Please enter 1 or 2");
            }
            System.out.println("Your total is $" + cart.calculatePrice() + ". Would you like to place the order? 1- Yes 2- No");
            flag1 = s.nextInt();

        }
    }
}
