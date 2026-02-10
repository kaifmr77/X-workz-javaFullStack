class ZomatoAccount{
     
	static void  createZomatoAccount(String emailId, String loginType, String userName, String password, int reviews, long userId){
	     
	     System.out.println("emailId: " + emailId);
	     System.out.println("loginType: " + loginType);
	     System.out.println("userName: " + userName);
	     System.out.println("password: " + password);
	     System.out.println("reviews: " + reviews);
	     System.out.println("userId: " + userId);
   
	   }
     public static void main(String[] arg){
	 
	   createZomatoAccount("user@zomato.com","Email","zom_user","zo@123",18,50505050L);
	 
	 }

}