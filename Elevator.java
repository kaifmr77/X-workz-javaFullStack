class Elevator {
    static boolean isOperating;

    static boolean onOrOff() {
        if (isOperating == false) {
            isOperating = true;
            System.out.println("Elevator is turned ON");
        } else if (isOperating == true) {
            isOperating = false;
            System.out.println("Elevator is turned OFF");
        }
        return isOperating;
    }
}
