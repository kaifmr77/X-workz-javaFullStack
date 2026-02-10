class NetflixAccount{

    static void createNetflixAccount(String app, String emailId, String plan,
                             String profileName, String password,
                             int watchHours, long profileId) {

        System.out.println("App: " + app);
        System.out.println("Email ID: " + emailId);
        System.out.println("Plan: " + plan);
        System.out.println("Profile Name: " + profileName);
        System.out.println("Password: " + password);
        System.out.println("Watch Hours: " + watchHours);
        System.out.println("Profile ID: " + profileId);
    }

    public static void main(String[] a) {
        createNetflixAccount("Netflix", "user@netflix.com", "Premium",
                     "User1", "nf@123", 120, 80808080L);
    }
}
