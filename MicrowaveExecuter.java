class MicrowaveExecuter {
    public static void main(String[] args) {
        boolean refOn = Microwave.onOrOff();
        System.out.println("Microwave status: " + refOn);
        //boolean refOff = Microwave.onOrOff();
        //System.out.println("Microwave status: " + refOff);
        Microwave.increaseTemperature();
        Microwave.decreaseTemperature();
    }
}