class NetflixExecutor {
    public static void main(String[] args) {

        Netflix netflix = new Netflix();

        netflix.addWebSeries("Stranger Things");
        netflix.addWebSeries("Money Heist");
        netflix.addWebSeries("Dark");
        netflix.addWebSeries("Breaking Bad");
        netflix.addWebSeries("Squid Game");
        netflix.addWebSeries("Narcos");
        netflix.addWebSeries("The Witcher");
        netflix.addWebSeries("Lucifer");
        netflix.addWebSeries("Wednesday");
        netflix.addWebSeries("The Crown");
        netflix.addWebSeries("Ozark");
        netflix.addWebSeries("Peaky Blinders");
        netflix.addWebSeries("You");
        netflix.addWebSeries("Elite");
        netflix.addWebSeries("Manifest");
        netflix.addWebSeries("1899");
        netflix.addWebSeries("Black Mirror");
        netflix.addWebSeries("Vikings");

        netflix.getWebSeries();
    }
}