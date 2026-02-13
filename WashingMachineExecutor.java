class WashingMachineExecutor{
    public static void main(String[] args){
        double price = WashingMachine.getPrice();
        String brand = WashingMachine.getBrand();
        int capacity = WashingMachine.getCapacity();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Capacity: " + capacity + " Kg");
    }
}