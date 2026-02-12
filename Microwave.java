class Microwave{
      static boolean isOn;
      static int currentTemperature;
      static int maxTemperature = 5;
      static int minTemperature;
      
      static boolean onOrOff(){
           if(isOn==false){
             isOn=true;
             System.out.println("The Microwave is turned on..");
           }else if(isOn==true){
             isOn=false;
             System.out.println("The Microwave is turned off..");
           }
         return isOn;
       }
       
       static void increaseTemperature(){
           System.out.println("increaseTemperature is invoked..");
           System.out.println("no of arg:" +0);
           if(isOn == true){
               if(currentTemperature < maxTemperature){
                   currentTemperature = currentTemperature+1;
                   System.out.println("the currentTemperature is: "+currentTemperature);
               }else{
                   System.out.println("maximum temperature reached...");
               }
           }else{
              System.out.println("Your Microwave is Off pls Switch On Microwave....");
           }
       }
       
       static void decreaseTemperature(){
           System.out.println("decreaseTemperature is invoked");
           System.out.println("no of arg:" +0);
           if(isOn == true){
               if(currentTemperature > minTemperature){
                   currentTemperature = currentTemperature-1;
                   System.out.println("the currentTemperature is: "+currentTemperature);
               }else{
                   System.out.println("minimum temperature reached...");
               }
           }else{
              System.out.println("Your Microwave is Off pls Switch On Microwave....");
           }
       }
}
