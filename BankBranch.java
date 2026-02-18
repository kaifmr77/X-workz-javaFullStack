class BankBranch{
    public static void main(String[] bank){
        String bankName = "State Bank of India";
        String branchManager = "Mr. Raghav";
        String area = "Jayanagar";
        String accounts[] = {"Savings","Current","Fixed Deposit","Recurring Deposit","Loan"};
        String staff[] = {"Clerk","Cashier","Officer","Manager","Security"};

        System.out.println("Bank Name: " + bankName);
        System.out.println("Branch Manager: " + branchManager);
        System.out.println("Area: " + area);

        System.out.println("Types of Accounts: " + accounts.length);
        for(String acc : accounts){
            System.out.println(acc);
        }

        System.out.println("Staff Roles: " + staff.length);
        for(String role : staff){
            System.out.println(role);
        }
    }
}
