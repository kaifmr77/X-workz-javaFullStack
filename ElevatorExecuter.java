class ElevatorExecuter {
    public static void main(String[] args) {
        boolean refOn = Elevator.onOrOff();
        System.out.println("Elevator status: " + refOn);
        //boolean refOff = Elevator.onOrOff();
        //System.out.println("Elevator status: " + refOff);
		
		Elevator.moveUpWards();
		Elevator.moveUpWards();
		Elevator.moveUpWards();
		
		Elevator.moveDownWords();
		Elevator.moveDownWords();
		Elevator.moveDownWords();
    }
}
