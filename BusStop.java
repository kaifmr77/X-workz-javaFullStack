class BusStop{
    public static void main(String[] bus){
        String stopName = "Majestic Bus Stop";
        String city = "Bangalore";
        String area = "City Center";
        String routes[] = {"Route 201","Route 215","Route 330","Route 401","Route 500"};
        String facilities[] = {"Shelter","Seating","Ticket Counter","Digital Board","Restroom"};

        System.out.println("Bus Stop Name: " + stopName);
        System.out.println("City: " + city);
        System.out.println("Area: " + area);

        System.out.println("Number of Routes: " + routes.length);
        for(String route : routes){
            System.out.println(route);
        }

        System.out.println("Facilities Available: " + facilities.length);
        for(String facility : facilities){
            System.out.println(facility);
        }
    }
}
