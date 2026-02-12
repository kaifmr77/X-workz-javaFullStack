class BluetoothHeadset {
    static boolean isConnected;

    static boolean onOrOff() {
        if (isConnected == false) {
            isConnected = true;
            System.out.println("Bluetooth Headset is turned ON");
        } else if (isConnected == true) {
            isConnected = false;
            System.out.println("Bluetooth Headset is turned OFF");
        }
        return isConnected;
    }
}

