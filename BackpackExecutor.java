class BackpackExecutor{
    public static void main(String[] args){
        double price = Backpack.getPrice();
        int capacity = Backpack.getCapacity();

        System.out.println("Capacity: " + capacity + " Litres");
        System.out.println("Price: " + price);
    }
}