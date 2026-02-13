class DroneExecutor{
    public static void main(String[] args){
        double price = Drone.getPrice();
        int flightTime = Drone.getFlightTime();

        System.out.println("Flight Time: " + flightTime + " minutes");
        System.out.println("Price: " + price);
    }
}