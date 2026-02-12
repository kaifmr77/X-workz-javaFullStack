class PowerBank {
    static boolean isSupplying;

    static boolean onOrOff() {
        if (isSupplying == false) {
            isSupplying = true;
            System.out.println("PowerBank is turned ON");
        } else if (isSupplying == true) {
            isSupplying = false;
            System.out.println("PowerBank is turned OFF");
        }
        return isSupplying;
    }
}

