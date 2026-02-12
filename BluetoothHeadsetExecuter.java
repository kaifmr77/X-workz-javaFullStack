class BluetoothHeadsetExecuter {
    public static void main(String[] args) {
        boolean refOn = BluetoothHeadset.onOrOff();
        System.out.println("Bluetooth Headset status: " + refOn);
        boolean refOff = BluetoothHeadset.onOrOff();
        System.out.println("Bluetooth Headset status: " + refOff);
    }
}