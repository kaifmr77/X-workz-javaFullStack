class KeyboardExecutor{
    public static void main(String[] args){
        double price = Keyboard.getPrice();
        String type = Keyboard.getType();

        System.out.println("Type: " + type);
        System.out.println("Price: " + price);
    }
}