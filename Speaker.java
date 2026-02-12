class Speaker{
      static boolean isConnected;
	  static int currentVolume;
	  static int maxVolume = 8;
	  static int minVolume;
	  
	  static boolean onOrOff(){
	       if(isConnected==false){
		     isConnected=true;
			 System.out.println("The speaker is turned on..");
		   }else if(isConnected==true){
		     isConnected=false;
			 System.out.println("the speaker is turned off..");
		   }
		 return isConnected;
	   }
	   //increase volume functionality
	   
	   static void increaseVolume(){
		   System.out.println("increasevolume is invoked..");
		   System.out.println("no of arg:" +0);
		   if(isConnected == true){
			   //if(0<8)
			   if(currentVolume < maxVolume){
				   currentVolume = currentVolume+1;
				   System.out.println("the currentVolume is: "+currentVolume);
			   }else{
				   System.out.println("maximum volume reached...");
			   }
		   }else{
			  System.out.println("Your speaker is Off pls Switch On Speaker....");
		   }
	   }
	   
	   static void decreaseVolume(){
		   System.out.println("decreaseVolume is invoked");
		   System.out.println("no of arg:" +0);
		   if(isConnected == true){
			   //if(0<8)
			   if(currentVolume > minVolume){
				   currentVolume = currentVolume-1;
				   System.out.println("the currentVolume is: "+currentVolume);
			   }else{
				   System.out.println("minimum volume reached...");
			   }
		   }else{
			  System.out.println("Your speaker is Off pls Switch On Speaker....");
		   }
	   }
		   
		   
	   

}