class PrinterExecutor{
    public static void main(String[] args){
        double price = Printer.getPrice();
        String brand = Printer.getBrand();
        int speed = Printer.getPrintSpeed();

        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Print Speed: " + speed + " ppm");
    }
}