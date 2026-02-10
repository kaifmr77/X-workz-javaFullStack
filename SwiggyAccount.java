class SwiggyAccount {

    static void createSwiggyAccount(String app, String mobile, String loginType,
                            String userName, String password,
                            int orders, long userId) {

        System.out.println("App: " + app);
        System.out.println("Mobile: " + mobile);
        System.out.println("Login Type: " + loginType);
        System.out.println("User Name: " + userName);
        System.out.println("Password: " + password);
        System.out.println("Total Orders: " + orders);
        System.out.println("User ID: " + userId);
    }

    public static void main(String[] a) {
        createSwiggyAccount(
            "Swiggy",
            "9123456789",
            "OTP",
            "food_user",
            "sw@123",
            45,
            60606060L
        );
    }
}
