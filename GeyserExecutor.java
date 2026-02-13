class GeyserExecutor{
    public static void main(String[] args){
        double price = Geyser.getPrice();
        int capacity = Geyser.getCapacity();

        System.out.println("Capacity: " + capacity + " Litres");
        System.out.println("Price: " + price);
    }
}
