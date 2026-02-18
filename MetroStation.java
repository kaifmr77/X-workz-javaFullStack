class MetroStation{
    public static void main(String[] metro){
        String stationName = "Majestic Metro Station";
        String city = "Bangalore";
        String line = "Purple Line";
        String platforms[] = {"Platform 1","Platform 2","Platform 3","Platform 4","Platform 5"};
        String services[] = {"Ticket Counter","Lift","Escalator","Restrooms","Help Desk"};

        System.out.println("Station Name: " + stationName);
        System.out.println("City: " + city);
        System.out.println("Line: " + line);

        System.out.println("Number of Platforms: " + platforms.length);
        for(String platform : platforms){
            System.out.println(platform);
        }

        System.out.println("Services Provided: " + services.length);
        for(String service : services){
            System.out.println(service);
        }
    }
}
