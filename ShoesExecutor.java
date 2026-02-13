class ShoesExecutor{
    public static void main(String[] args){
        double price = Shoes.getPrice();
        String type = Shoes.getType();

        System.out.println("Type: " + type);
        System.out.println("Price: " + price);
    }
}