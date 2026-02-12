class RouterExecuter {
    public static void main(String[] args) {
        boolean refOn = Router.onOrOff();
        System.out.println("Router status: " + refOn);
        /*boolean refOff = Router.onOrOff();
        System.out.println("Router status: " + refOff);*/
		Router.increaseSignal();
		Router.decreaseSignal();

    }
}