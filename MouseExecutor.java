class MouseExecutor{
    public static void main(String[] args){
        double price = Mouse.getPrice();
        int dpi = Mouse.getDPI();

        System.out.println("Price: " + price);
        System.out.println("DPI: " + dpi);
    }
}