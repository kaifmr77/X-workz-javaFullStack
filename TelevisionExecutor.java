class TelevisionExecutor {
    public static void main(String[] args) {

        Television tv = new Television();

        tv.addChannel("Star Plus");
        tv.addChannel("Zee TV");
        tv.addChannel("Colors");
        tv.addChannel("Sony TV");
        tv.addChannel("Star Sports");
        tv.addChannel("Sony Sports");
        tv.addChannel("Discovery");
        tv.addChannel("National Geographic");
        tv.addChannel("Cartoon Network");
        tv.addChannel("Pogo");
        tv.addChannel("Nick");
        tv.addChannel("History TV18");
        tv.addChannel("Animal Planet");
        tv.addChannel("DD National");
        tv.addChannel("Sun TV");
        tv.addChannel("Udaya TV");
        tv.addChannel("Public TV");

        tv.getChannels();
    }
}