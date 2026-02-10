class GitHubAccount{
      static void createGitHubAccount(String email,String password,String userName,String yourCountryOrRegion,boolean emailPreferences){
	   
	   
	      System.out.println("Email Address: " + email);
          System.out.println("Password: " + password);
          System.out.println("Username: " + userName);
          System.out.println("Country/Region: " + yourCountryOrRegion);
          System.out.println("Email Preferences Enabled: " + emailPreferences);
	   }
       public static void main(String[] a){
	      createGitHubAccount("nvd@mail.com","vfugui","kaifAtGithub","India",true);
	   }


}