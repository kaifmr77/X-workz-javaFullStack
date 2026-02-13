class SmartWatchExecutor{
    public static void main(String[] args){
        double price = SmartWatch.getPrice();
        String display = SmartWatch.getDisplay();

        System.out.println("Display: " + display);
        System.out.println("Price: " + price);
    }
}