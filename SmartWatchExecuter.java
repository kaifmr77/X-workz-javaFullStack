class SmartWatchExecuter {
    public static void main(String[] args) {
        boolean refOn = SmartWatch.onOrOff();
        System.out.println("SmartWatch status: " + refOn);
        //boolean refOff = SmartWatch.onOrOff();
        //System.out.println("SmartWatch status: " + refOff);
		SmartWatch.increaseBrightness();
		SmartWatch.decreaseBrightness();
    }
}