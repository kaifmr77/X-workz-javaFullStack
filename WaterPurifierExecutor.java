class WaterPurifierExecutor{
    public static void main(String[] args){
        double price = WaterPurifier.getPrice();
        String type = WaterPurifier.getPurificationType();

        System.out.println("Type: " + type);
        System.out.println("Price: " + price);
    }
}
