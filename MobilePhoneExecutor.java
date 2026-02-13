class MobilePhoneExecutor{
    public static void main(String[] args){
        double price = MobilePhone.getPrice();
        String brand = MobilePhone.getBrand();
        String camera = MobilePhone.getCamera();

        System.out.println("Mobile Brand: " + brand);
        System.out.println("Mobile Price: " + price);
        System.out.println("Camera: " + camera);
    }
}