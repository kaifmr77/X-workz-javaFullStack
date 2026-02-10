class YoutubeAccount{

     static void  createyoutubeAccount(String emailId,String loginType,String channelName,String password,long channelId){
	
	        System.out.println("emailId: " + emailId);
	        System.out.println("loginType: " + loginType);
	        System.out.println("channelName: " + channelName);
	        System.out.println("password: " + password);
	        System.out.println("channelId: " + channelId);
	  }
       public static void main(String[] a){
	   
	       createyoutubeAccount("user@gmail.com","Google","TechChannel","yt@123",555444333L);
	   }



}