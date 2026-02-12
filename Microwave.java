class Microwave {
    static boolean isHeating;

    static boolean onOrOff() {
        if (isHeating == false) {
            isHeating = true;
            System.out.println("Microwave is turned ON");
        } else if (isHeating == true) {
            isHeating = false;
            System.out.println("Microwave is turned OFF");
        }
        return isHeating;
    }
}

