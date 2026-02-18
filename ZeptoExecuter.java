class ZeptoExecuter{
     public static void main(String[] arg){
	     String foodName = "Butter 500g";
		 double getPriceInfo = Zepto.getFoodPrice(foodName);
		 System.out.println("The price of  "+ foodName + " is:" +getPriceInfo);
	 }
}