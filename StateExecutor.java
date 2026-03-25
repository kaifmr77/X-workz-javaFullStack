class StateExecutor {
    public static void main(String[] args) {

        State state = new State();

        state.addHighwayName("NH44");
        state.addHighwayName("NH75");
        state.addHighwayName("NH48");
        state.addHighwayName("NH69");
        state.addHighwayName("NH50");
        state.addHighwayName("NH367");
        state.addHighwayName("NH150A");
        state.addHighwayName("NH948");
        state.addHighwayName("NH766");

        state.getHighwayNames();
    }
}