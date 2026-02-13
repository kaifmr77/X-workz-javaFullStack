class AirConditionerExecutor{
    public static void main(String[] args){
        double price = AirConditioner.getPrice();
        String brand = AirConditioner.getBrand();
        double capacity = AirConditioner.getCapacity();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Capacity: " + capacity + " Ton");
    }
}