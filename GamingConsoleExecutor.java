class GamingConsoleExecutor{
    public static void main(String[] args){
        double price = GamingConsole.getPrice();
        String model = GamingConsole.getModel();

        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}