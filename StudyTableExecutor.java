class StudyTableExecutor{
    public static void main(String[] args){
        double price = StudyTable.getPrice();
        String material = StudyTable.getMaterial();

        System.out.println("Material: " + material);
        System.out.println("Price: " + price);
    }
}