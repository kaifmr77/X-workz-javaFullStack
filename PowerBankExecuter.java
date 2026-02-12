class PowerBankExecuter {
    public static void main(String[] args) {
        boolean refOn = PowerBank.onOrOff();
        System.out.println("PowerBank status: " + refOn);
        //boolean refOff = PowerBank.onOrOff();
        //System.out.println("PowerBank status: " + refOff);
		PowerBank.increaseLevel();
		PowerBank.decreaseLevel();
    }
}