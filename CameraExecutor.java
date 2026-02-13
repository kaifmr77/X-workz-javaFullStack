class CameraExecutor{
    public static void main(String[] args){
        double price = Camera.getPrice();
        String brand = Camera.getBrand();
        String resolution = Camera.getResolution();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Resolution: " + resolution);
    }
}
