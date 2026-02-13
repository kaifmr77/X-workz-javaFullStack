class TabletExecutor{
    public static void main(String[] args){
        double price = Tablet.getPrice();
        int storage = Tablet.getStorage();

        System.out.println("Storage: " + storage + "GB");
        System.out.println("Price: " + price);
    }
}