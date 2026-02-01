package e.commerce;

public class Cart {

    private int customerId;
    private int nProducts;
    product products[];

    Cart(int customerId, int nProducts, Customer customer) {
        this.customerId = customer.getCustomerId();
        this.nProducts = Math.abs(nProducts);
        products = new product[nProducts];

    }

    public void setCustomerId(int customerId) {
        this.customerId = Math.abs(customerId);
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setNProducts(int nProducts) {
        this.nProducts = Math.abs(nProducts);
    }

    public int getNProducts() {
        return nProducts;
    }

    public void setProducts(product[] product) {
        this.products = product;
    }

    public product[] getProduct() {
        return products;
    }

    int count = 0;

    public void addProduct(product product) {
        products[count] = product;
        count++;
    }

    public product[] removeProduct(product product, product[] products) {
        //Checks if the input array products is null or empty. If it is, it returns the input array as it is, indicating that there are no products to remove
        if (products == null || products.length == 0) {
            return products;
        } else {
            //Initializes a counter count to keep track of the number of products in the new array
            int count = 0;
            //Initializes a new array new_products with a size one less than the original array, assuming one product will be removed
            product[] new_products = new product[products.length - 1];
            //Initializes a boolean flag to indicate whether the specified product has been found in the array
            boolean flag = false;
            for (int i = 0; i < products.length; i++) {
                //if the specified product is found (products[i] == product) and the flag is not set, it sets the flag to true, indicating that the product has been found and will be removed
                if (!flag && products[i] == product) {
                    flag = true;
                    //Otherwise, it copies each product from the original array to the new array (new_products), excluding the specified product
                } else {
                    new_products[count] = products[i];
                    count++;
                }
            }
            //Sets the products field of the class to the new array new_products
            setProducts(new_products);
            //Sets the nProducts field of the class to the length of the new array new_products
            setNProducts(new_products.length);
            //Returns the new array new_products, which contains all the original products except the specified product
            return new_products;
        }
    }

    public float calculatePrice() {
        float totalPrice = 0;
        for (int i = 0; i < nProducts; i++) {
            totalPrice += products[i].getPrice();
        }
        return totalPrice;
    }

    public Order placeOrder(int orderId, Cart cart) {
        Order order = new Order(orderId, cart);
        return order;
    }

    public boolean isProductInArray(product[] products, product product) {
        for (int i = 0; i < nProducts; i++) {
            if (product.equals(product)) {
                return true;
            }
        }
        return false;
    }
}
