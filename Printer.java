class Printer{
      static boolean isConnected;
      static int currentCopies;
      static int maxCopies = 5;
      static int minCopies;
      
      static boolean onOrOff(){
           if(isConnected==false){
             isConnected=true;
             System.out.println("The Printer is turned on..");
           }else if(isConnected==true){
             isConnected=false;
             System.out.println("The Printer is turned off..");
           }
         return isConnected;
       }
       
       static void increaseCopies(){
           System.out.println("increaseCopies is invoked..");
           System.out.println("no of arg:" +0);
           if(isConnected == true){
               if(currentCopies < maxCopies){
                   currentCopies = currentCopies+1;
                   System.out.println("the currentCopies is: "+currentCopies);
               }else{
                   System.out.println("maximum copies reached...");
               }
           }else{
              System.out.println("Your Printer is Off pls Switch On Printer....");
           }
       }
       
       static void decreaseCopies(){
           System.out.println("decreaseCopies is invoked");
           System.out.println("no of arg:" +0);
           if(isConnected == true){
               if(currentCopies > minCopies){
                   currentCopies = currentCopies-1;
                   System.out.println("the currentCopies is: "+currentCopies);
               }else{
                   System.out.println("minimum copies reached...");
               }
           }else{
              System.out.println("Your Printer is Off pls Switch On Printer....");
           }
       }
}
