class MovieTheatre{
    public static void main(String[] mov){
        String name = "PVR Cinemas";
        String manager = "Sanjay";
        String location = "Orion Mall";
        String screens[] = {"Screen 1","Screen 2","Screen 3","Screen 4","IMAX"};
        String movies[] = {"Leo","Salaar","Jawan","KGF","Avatar"};

        System.out.println("Theatre Name: " + name);
        System.out.println("Manager: " + manager);
        System.out.println("Location: " + location);

        System.out.println("Number of Screens: " + screens.length);
        for(String screen : screens){
            System.out.println(screen);
        }

        System.out.println("Movies Running: " + movies.length);
        for(String movie : movies){
            System.out.println(movie);
        }
    }
}
