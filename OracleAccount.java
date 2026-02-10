class OracleAccount{

    static void createOracleAccount(String emailAddress, String password,
                               String reTypePassword, String country,
                               String givenName, String lastName,
                               String jobTitle, String phone,
                               String companyName, String address,
                               String city, int postalCode) {

        System.out.println("Email Address: " + emailAddress);
        System.out.println("Password: " + password);
        System.out.println("Re-type Password: " + reTypePassword);
        System.out.println("Country: " + country);
        System.out.println("First Name: " + givenName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Phone Number: " + phone);
        System.out.println("Company Name: " + companyName);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("Postal Code: " + postalCode);
    }

    public static void main(String[] oracle) {
        createOracleAccount(
            "hsh@gmail.com", "fuhkkdfgh", "fuhkkdfgh",
            "India", "Mohammed", "Kaif",
            "Software Engineer", "9663222874",
            "GMIT", "PB Road", "Davangere", 577006
        );
    }
}
