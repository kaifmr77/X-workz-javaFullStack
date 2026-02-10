class GoogleDriveAccount{
      static void createDriveAccount(String emailId,String loginType,String userName,String password,double storageUsed,long driveId){
	       System.out.println("emailId: " + emailId +
	          "\nloginType: " + loginType +
	          "\nuserName: " + userName +
	          "\npassword: " + password +
	          "\nstorageUsed: " + storageUsed +
	          "\ndriveId: " + driveId);
	  }
	  
	  public static void main(String[] a){
	  
	      createDriveAccount("user@gmail.com","Google","drive_user","gd@123",12.5d,90909090L);
	  
	  }


}