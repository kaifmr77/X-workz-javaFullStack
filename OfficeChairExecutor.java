class OfficeChairExecutor{
    public static void main(String[] args){
        double price = OfficeChair.getPrice();
        String material = OfficeChair.getMaterial();

        System.out.println("Material: " + material);
        System.out.println("Price: " + price);
    }
}
