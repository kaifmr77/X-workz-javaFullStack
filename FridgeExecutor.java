class FridgeExecutor{
    public static void main(String[] args){
        double price = Refrigerator.getPrice();
        int capacity = Refrigerator.getCapacity();

        System.out.println("Capacity: " + capacity + " Litres");
        System.out.println("Price: " + price);
    }
}