class SmartWatch {
    static boolean isActive;

    static boolean onOrOff() {
        if (isActive == false) {
            isActive = true;
            System.out.println("SmartWatch is turned ON");
        } else if (isActive == true) {
            isActive = false;
            System.out.println("SmartWatch is turned OFF");
        }
        return isActive;
    }
}


