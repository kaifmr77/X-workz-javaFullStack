class SmartWatch{
      static boolean isOn;
      static int currentBrightness;
      static int maxBrightness = 5;
      static int minBrightness;
      
      static boolean onOrOff(){
           if(isOn==false){
             isOn=true;
             System.out.println("The SmartWatch is turned on..");
           }else if(isOn==true){
             isOn=false;
             System.out.println("The SmartWatch is turned off..");
           }
         return isOn;
       }
       
       static void increaseBrightness(){
           System.out.println("increaseBrightness is invoked..");
           System.out.println("no of arg:" +0);
           if(isOn == true){
               if(currentBrightness < maxBrightness){
                   currentBrightness = currentBrightness+1;
                   System.out.println("the currentBrightness is: "+currentBrightness);
               }else{
                   System.out.println("maximum brightness reached...");
               }
           }else{
              System.out.println("Your SmartWatch is Off pls Switch On SmartWatch....");
           }
       }
       
       static void decreaseBrightness(){
           System.out.println("decreaseBrightness is invoked");
           System.out.println("no of arg:" +0);
           if(isOn == true){
               if(currentBrightness > minBrightness){
                   currentBrightness = currentBrightness-1;
                   System.out.println("the currentBrightness is: "+currentBrightness);
               }else{
                   System.out.println("minimum brightness reached...");
               }
           }else{
              System.out.println("Your SmartWatch is Off pls Switch On SmartWatch....");
           }
       }
}
