class FitnessBandExecutor{
    public static void main(String[] args){
        double price = FitnessBand.getPrice();
        int battery = FitnessBand.getBatteryLife();

        System.out.println("Battery: " + battery + " days");
        System.out.println("Price: " + price);
    }
}
