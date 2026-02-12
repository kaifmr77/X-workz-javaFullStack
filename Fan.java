class Fan {
    static boolean isRunning;
    static int currentSpeed;
    static int maxSpeed = 5;
    static int minSpeed;

    static boolean onOrOff() {
        if (isRunning == false) {
            isRunning = true;
            System.out.println("Fan is turned ON");
        } else if (isRunning == true) {
            isRunning = false;
            System.out.println("Fan is turned OFF");
        }
        return isRunning;
    }

    static void increaseSpeed() {
        System.out.println("increaseSpeed is invoked..");
        System.out.println("no of arg:" + 0);
        if (isRunning == true) {
            if (currentSpeed < maxSpeed) {
                currentSpeed = currentSpeed + 1;
                System.out.println("The current Speed is: " + currentSpeed);
            } else {
                System.out.println("Maximum speed reached...");
            }
        } else {
            System.out.println("Fan is OFF. Please switch ON Fan.");
        }
    }

    static void decreaseSpeed() {
        System.out.println("decreaseSpeed is invoked..");
        System.out.println("no of arg:" + 0);
        if (isRunning == true) {
            if (currentSpeed > minSpeed) {
                currentSpeed = currentSpeed - 1;
                System.out.println("The current Speed is: " + currentSpeed);
            } else {
                System.out.println("Minimum speed reached...");
            }
        } else {
            System.out.println("Fan is OFF. Please switch ON Fan.");
        }
    }
}
