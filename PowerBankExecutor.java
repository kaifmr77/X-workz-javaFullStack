class PowerBankExecutor{
    public static void main(String[] args){
        double price = PowerBank.getPrice();
        int capacity = PowerBank.getCapacity();

        System.out.println("Capacity: " + capacity + " mAh");
        System.out.println("Price: " + price);
    }
}