class InductionStoveExecutor{
    public static void main(String[] args){
        double price = InductionStove.getPrice();
        int power = InductionStove.getPower();

        System.out.println("Power: " + power + " Watts");
        System.out.println("Price: " + price);
    }
}
