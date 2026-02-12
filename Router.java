class Router {
    static boolean isConnected;

    static boolean onOrOff() {
        if (isConnected == false) {
            isConnected = true;
            System.out.println("Router is turned ON");
        } else if (isConnected == true) {
            isConnected = false;
            System.out.println("Router is turned OFF");
        }
        return isConnected;
    }
}


