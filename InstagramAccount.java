class InstagramAccount{
    static void createInstagramAccount(String mobileNumberOrEmail,String password,String birthday,String fullName,
	                                   String userName,int confirmationCode){
	
	        System.out.println("Enter Mobile number Or Email: "+mobileNumberOrEmail);
		    System.out.println("enter Password: "+password);
		    System.out.println("Birthday: "+birthday);
		    System.out.println("Full Name: "+fullName);
		    System.out.println("User Name: "+userName);
		    System.out.println("Enter confirmation code: "+confirmationCode);
	 
	}
	  public static void main(String[] a){
	     createInstagramAccount("kaig2gmail.com","bjfduig","02-08-2004","Mohammed kaif","Kaif@insta",010203);
	  
	  }
	
	}