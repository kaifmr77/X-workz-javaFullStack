class DroneExecuter {
    public static void main(String[] args) {
        boolean refOn = Drone.onOrOff();
        System.out.println("Drone status: " + refOn);
        boolean refOff = Drone.onOrOff();
        System.out.println("Drone status: " + refOff);
    }
}
