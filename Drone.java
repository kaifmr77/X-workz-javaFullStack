class Drone {
    static boolean isFlying;
	static int maxAltitude=5;
	static int minAltitude;
	static int currentAltitude;

    static boolean onOrOff() {
        if (isFlying == false) {
            isFlying = true;
            System.out.println("Drone is turned ON");
        } else if (isFlying == true) {
            isFlying = false;
            System.out.println("Drone is turned OFF");
        }
        return isFlying;
    }
	
	static void increaseAltitude(){
		System.out.println("increaseAltitude method is invoked..");
		System.out.println("no of args="+0);
		if(isFlying==true){
			if(currentAltitude<maxAltitude){
				currentAltitude=currentAltitude+1;
				System.out.println("the current altitude is:"+currentAltitude);
			}else{
				System.out.println("maximum altitude reached");
			}	
		}else{
			System.out.println("pls turn on the drone");
		}
	}
	
	static void decreaseAltitude(){
		System.out.println("decreaseAltitude method is invoked");
		System.out.println("no of args="+0);
		if(isFlying==true){
			if(currentAltitude>minAltitude){
				currentAltitude=currentAltitude-1;
				System.out.println("the altitude is decreased to:"+currentAltitude);
			}else{
				System.out.println("drone reacheed minimum altitude");
			}
		}else{
			System.out.println("before using drone pls power on ...");
		}
		
	}
}
