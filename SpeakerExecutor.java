class SpeakerExecutor{
    public static void main(String[] args){
        double price = Speaker.getPrice();
        int battery = Speaker.getBatteryLife();

        System.out.println("Battery: " + battery + " hours");
        System.out.println("Price: " + price);
    }
}
