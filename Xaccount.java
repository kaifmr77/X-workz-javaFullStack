class Xaccount {

    static void createXaccount(String name, String eMail,
                                 String dOB, int verificationCode) {

        System.out.println("Name: " + name);
        System.out.println("Email Address: " + eMail);
        System.out.println("Date of Birth: " + dOB);
        System.out.println("Verification Code: " + verificationCode);
    }

    public static void main(String[] twitter) {
        createXaccount(
            "Mohammed Kaif",
            "jjdj@mail",
            "02-08-2004",
            789
        );
    }
}
