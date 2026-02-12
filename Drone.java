class Drone {
    static boolean isFlying;

    static boolean onOrOff() {
        if (isFlying == false) {
            isFlying = true;
            System.out.println("Drone is turned ON");
        } else if (isFlying == true) {
            isFlying = false;
            System.out.println("Drone is turned OFF");
        }
        return isFlying;
    }
}
