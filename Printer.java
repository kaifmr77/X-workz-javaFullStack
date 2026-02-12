class Printer {
    static boolean isPrinting;

    static boolean onOrOff() {
        if (isPrinting == false) {
            isPrinting = true;
            System.out.println("Printer is turned ON");
        } else if (isPrinting == true) {
            isPrinting = false;
            System.out.println("Printer is turned OFF");
        }
        return isPrinting;
    }
}
