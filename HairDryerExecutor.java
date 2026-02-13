class HairDryerExecutor{
    public static void main(String[] args){
        double price = HairDryer.getPrice();
        int power = HairDryer.getPower();

        System.out.println("Power: " + power + " Watts");
        System.out.println("Price: " + price);
    }
}