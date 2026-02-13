class MixerGrinderExecutor{
    public static void main(String[] args){
        double price = MixerGrinder.getPrice();
        int power = MixerGrinder.getPower();

        System.out.println("Power: " + power + " Watts");
        System.out.println("Price: " + price);
    }
}