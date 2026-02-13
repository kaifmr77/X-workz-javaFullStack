class HeadphonesExecutor{
    public static void main(String[] args){
        double price = Headphones.getPrice();
        String brand = Headphones.getBrand();
        int battery = Headphones.getBatteryLife();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Battery Life: " + battery + " hours");
    }
}
