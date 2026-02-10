class RedCrossBlood{
	  
	  static void createDonorAccount(String emailId, int donorId ,String firstName, String lastName, String userName, int zipCode, String password, String repeatPassword){
	         System.out.println("Donor Email is: "+emailId); 
			 System.out.println("Donor ID:"+donorId); 
			 System.out.println("First Name:"+firstName); 
			 System.out.println("Last Name:"+lastName); 
			 System.out.println("User Name is:"+userName); 
         	 System.out.println("Zip code:"+zipCode); 
		     System.out.println("Password:"+password); 
		     System.out.println("Repeat Password:"+repeatPassword); 
		
	  
	  
	  }
      public static void main(String[] blood){
	         
			createDonorAccount("kaif@gmail",1000,"Md","Kaif","mdKaif",577218,"Kaif@111","Kaif@111");
	  
	  
	  }


}