class FanExecuter{
     public static void main(String[] fan){
	     boolean refOn=Fan.onOrOff();
		 System.out.println("the fan is connected to electricity:"+refOn);
		 boolean refOff=Fan.onOrOff();
		 System.out.println("the fan is not connected to electricity: "+refOff);
	 }
}