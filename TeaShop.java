class TeaShop{
   public static void main(String[] tea){
   
         String availableItems[] = {
         "Plain Tea", "Milk Tea", "Ginger Tea", "Masala Tea", "Green Tea",
         "Lemon Tea", "Black Tea", "Elaichi Tea", "Tulsi Tea", "Saffron Tea",
         "Cold Tea", "Iced Lemon Tea", "Rose Tea", "Chocolate Tea",
         "Filter Coffee", "Black Coffee", "Cold Coffee",
         "Boost", "Horlicks", "Bournvita"
      };
     
	/* String plainTeaFromArray = availableItems[0];
	 String milkTeaFromArray = availableItems[1];
	 String gingerTeaFromArray = availableItems[2];
	 String masalaTeaFromArray = availableItems[3];
	 String greenTeaFromArray = availableItems[4];
     String blackTeaFromArray = availableItems[5];
     String elaichiTeaFromArray = availableItems[6];
     String tulsiTeaFromArray = availableItems[7];
    */
     System.out.println("the number of types of tea is:"+ availableItems.length);
     /*System.out.println(plainTeaFromArray);	 
     System.out.println(milkTeaFromArray);
	 System.out.println(masalaTeaFromArray); //for elabroted understanding
	 System.out.println(gingerTeaFromArray);
	 System.out.println(blackTeaFromArray);
	 System.out.println(elaichiTeaFromArray);
	 System.out.println(tulsiTeaFromArray);*/
	 
	// System.out.println(plainTeaFromArray + " " +milkTeaFromArray+ "  " +masalaTeaFromArray+"  "+gingerTeaFromArray ); //concatinating multiple sops
	
	for(String itemsInTeaShop:availableItems){
		System.out.println(itemsInTeaShop);  //for each to automate above types
		
	}
	
     



 	 
   }

}