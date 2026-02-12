class Elevator {
    static boolean isOperating;
	static int maxFloor = 5;
	static int minFloor;
	static int currentFloor;

    static boolean onOrOff() {
        if (isOperating == false) {
            isOperating = true;
            System.out.println("Elevator is turned ON");
        } else if (isOperating == true) {
            isOperating = false;
            System.out.println("Elevator is turned OFF");
        }
        return isOperating;
    }
	static void moveUpWards(){
		System.out.println("The moveUpWards method is called");
		if(isOperating == true){
			if(currentFloor < maxFloor){
				currentFloor = currentFloor +1;
				System.out.println("The Current floor is:"+currentFloor);
			}else{
				System.out.println("Escalator reached last floor");
			}
		}else{
			System.out.println("escalator is shut...");
		}
	}
	
	static void moveDownWords(){
		System.out.println("The moveDownWords method is called");
		if(isOperating == true){
			if(currentFloor<maxFloor){
				currentFloor=currentFloor-1;
				System.out.println("the current floor is"+currentFloor);
			}else{
				System.out.println("reached lower most floor");
			}
		}else{
			System.out.println("escalator is shut...");
		}
	}
}
