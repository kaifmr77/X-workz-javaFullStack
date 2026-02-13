class BedExecutor{
    public static void main(String[] args){
        double price = Bed.getPrice();
        String size = Bed.getSize();

        System.out.println("Size: " + size);
        System.out.println("Price: " + price);
    }
}
