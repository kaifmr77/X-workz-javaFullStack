class TravelAgencyExecutor {
    public static void main(String[] args) {

        TravelAgency travel = new TravelAgency();

        travel.addPlace("Goa");
        travel.addPlace("Ooty");
        travel.addPlace("Manali");
        travel.addPlace("Shimla");
        travel.addPlace("Mysore");
        travel.addPlace("Coorg");
        travel.addPlace("Munnar");
        travel.addPlace("Leh Ladakh");
        travel.addPlace("Jaipur");
        travel.addPlace("Udaipur");
        travel.addPlace("Kerala");
        travel.addPlace("Rishikesh");
        travel.addPlace("Darjeeling");
        travel.addPlace("Kodaikanal");
        travel.addPlace("Hampi");
        travel.addPlace("Andaman");
        travel.addPlace("Meghalaya");

        travel.getPlaces();
    }
}