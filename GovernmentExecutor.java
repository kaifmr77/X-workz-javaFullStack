class GovernmentExecutor {
    public static void main(String[] args) {

        Government govt = new Government();

        govt.addExamName("UPSC");
        govt.addExamName("KPSC");
        govt.addExamName("SSC");
        govt.addExamName("Banking");
        govt.addExamName("Railway");
        govt.addExamName("NEET");
        govt.addExamName("JEE");
        govt.addExamName("NDA");
        govt.addExamName("CDS");

        govt.getExamNames();
    }
}