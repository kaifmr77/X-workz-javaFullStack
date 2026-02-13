class LaptopExecutor{
    public static void main(String[] args){
        double price = Laptop.getPrice();
        String brand = Laptop.getBrand();
        String processor = Laptop.getProcessor();

        System.out.println("Laptop Brand: " + brand);
        System.out.println("Laptop Price: " + price);
        System.out.println("Processor: " + processor);
    }
}