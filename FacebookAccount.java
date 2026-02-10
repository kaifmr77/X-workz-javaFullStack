class FacebookAccount{
       
	   static void createFacebookAccount( String firstName,String surName,int dateInDob,String monthInDob,int yearInDob,String gender,String email,String mobileNo,String newPassword){
	   
	      System.out.println("First Name: " + firstName);
          System.out.println("Surname: " + surName);
          System.out.println("Date of Birth: " + dateInDob + " " + monthInDob + " " + yearInDob);
          System.out.println("Gender: " + gender);
          System.out.println("Email Address: " + email);
          System.out.println("Mobile Number: " + mobileNo);
          System.out.println("New Password: " + newPassword);
	   }
       public static void main(String[] a){
	   
	       createFacebookAccount("Mohammed","kaif",2,"august",2004,"Male","gdfgfgug@maiil.com","9663222714","bjvhiofhoiWE");
	   
	   }

}