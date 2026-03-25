class ECommerceExecutor {
    public static void main(String[] args) {

        ECommerce ecommerce = new ECommerce();

        ecommerce.addProduct("Laptop");
        ecommerce.addProduct("Mobile");
        ecommerce.addProduct("Headphones");
        ecommerce.addProduct("Keyboard");
        ecommerce.addProduct("Mouse");
        ecommerce.addProduct("Smart Watch");
        ecommerce.addProduct("Camera");
        ecommerce.addProduct("Speaker");
        ecommerce.addProduct("Tablet");
        ecommerce.addProduct("Power Bank");

        ecommerce.getProducts();
    }
}