class Fan{
     static boolean isRotating;
	 
	 static boolean onOrOff(){
	      if(isRotating==false){
		    isRotating=true;
			System.out.println("The fan is turned on:");
		}else if(isRotating==true){
		     isRotating=false;
			 System.out.println("The fan is turned Off:");
		}
	return isRotating;
	   
	 }
}