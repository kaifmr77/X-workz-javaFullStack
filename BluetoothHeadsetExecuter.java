class BluetoothHeadsetExecuter {
    public static void main(String[] args) {
        boolean refOn = BluetoothHeadset.onOrOff();
        System.out.println("Bluetooth Headset status: " + refOn);
		
        BluetoothHeadset.increaseVolume();
		BluetoothHeadset.increaseVolume();
		BluetoothHeadset.increaseVolume();
		BluetoothHeadset.increaseVolume();
		BluetoothHeadset.increaseVolume();
		
		BluetoothHeadset.decreaseVolume();
		BluetoothHeadset.decreaseVolume();
		BluetoothHeadset.decreaseVolume();
		BluetoothHeadset.decreaseVolume();
		BluetoothHeadset.decreaseVolume();
    }
}