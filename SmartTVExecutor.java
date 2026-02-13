class SmartTVExecutor{
    public static void main(String[] args){
        double price = SmartTV.getPrice();
        String brand = SmartTV.getBrand();
        int size = SmartTV.getScreenSize();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Screen Size: " + size + " inches");
    }
}