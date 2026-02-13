class SofaExecutor{
    public static void main(String[] args){
        double price = Sofa.getPrice();
        String capacity = Sofa.getSeatingCapacity();

        System.out.println("Seating: " + capacity);
        System.out.println("Price: " + price);
    }
}