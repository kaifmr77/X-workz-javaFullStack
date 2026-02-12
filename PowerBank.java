class PowerBank{
      static boolean isCharging;
      static int currentLevel;
      static int maxLevel = 5;
      static int minLevel;
      
      static boolean onOrOff(){
           if(isCharging==false){
             isCharging=true;
             System.out.println("The PowerBank is turned on..");
           }else if(isCharging==true){
             isCharging=false;
             System.out.println("The PowerBank is turned off..");
           }
         return isCharging;
       }
       
       static void increaseLevel(){
           System.out.println("increaseLevel is invoked..");
           System.out.println("no of arg:" +0);
           if(isCharging == true){
               if(currentLevel < maxLevel){
                   currentLevel = currentLevel+1;
                   System.out.println("the currentLevel is: "+currentLevel);
               }else{
                   System.out.println("maximum level reached...");
               }
           }else{
              System.out.println("Your PowerBank is Off pls Switch On PowerBank....");
           }
       }
       
       static void decreaseLevel(){
           System.out.println("decreaseLevel is invoked");
           System.out.println("no of arg:" +0);
           if(isCharging == true){
               if(currentLevel > minLevel){
                   currentLevel = currentLevel-1;
                   System.out.println("the currentLevel is: "+currentLevel);
               }else{
                   System.out.println("minimum level reached...");
               }
           }else{
              System.out.println("Your PowerBank is Off pls Switch On PowerBank....");
           }
       }
}
