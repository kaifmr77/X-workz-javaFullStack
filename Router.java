class Router{
      static boolean isConnected;
      static int currentSignal;
      static int maxSignal = 5;
      static int minSignal;
      
      static boolean onOrOff(){
           if(isConnected==false){
             isConnected=true;
             System.out.println("The Router is turned on..");
           }else if(isConnected==true){
             isConnected=false;
             System.out.println("The Router is turned off..");
           }
         return isConnected;
       }
       
       static void increaseSignal(){
           System.out.println("increaseSignal is invoked..");
           System.out.println("no of arg:" +0);
           if(isConnected == true){
               if(currentSignal < maxSignal){
                   currentSignal = currentSignal+1;
                   System.out.println("the currentSignal is: "+currentSignal);
               }else{
                   System.out.println("maximum signal reached...");
               }
           }else{
              System.out.println("Your Router is Off pls Switch On Router....");
           }
       }
       
       static void decreaseSignal(){
           System.out.println("decreaseSignal is invoked");
           System.out.println("no of arg:" +0);
           if(isConnected == true){
               if(currentSignal > minSignal){
                   currentSignal = currentSignal-1;
                   System.out.println("the currentSignal is: "+currentSignal);
               }else{
                   System.out.println("minimum signal reached...");
               }
           }else{
              System.out.println("Your Router is Off pls Switch On Router....");
           }
       }
}
