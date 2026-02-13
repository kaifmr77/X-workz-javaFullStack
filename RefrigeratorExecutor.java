class RefrigeratorExecutor{
    public static void main(String[] args){
        double price = Refrigerator.getPrice();
        String brand = Refrigerator.getBrand();
        int capacity = Refrigerator.getCapacity();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Capacity: " + capacity + " Litres");
    }
}