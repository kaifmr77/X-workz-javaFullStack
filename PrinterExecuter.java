class PrinterExecuter {
    public static void main(String[] args) {
        boolean refOn = Printer.onOrOff();
        System.out.println("Printer status: " + refOn);
        //boolean refOff = Printer.onOrOff();
        //System.out.println("Printer status: " + refOff);
		Printer.increaseCopies();
		Printer.decreaseCopies();
    }
}
