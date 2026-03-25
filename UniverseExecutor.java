class UniverseExecutor {
    public static void main(String[] args) {

        Universe universe = new Universe();

        universe.addGalaxy("Milky Way");
        universe.addGalaxy("Andromeda");
        universe.addGalaxy("Triangulum");
        universe.addGalaxy("Whirlpool");
        universe.addGalaxy("Sombrero");
        universe.addGalaxy("Pinwheel");
        universe.addGalaxy("Cartwheel");
        universe.addGalaxy("Cigar Galaxy");
        universe.addGalaxy("Black Eye Galaxy");
        universe.addGalaxy("Sunflower Galaxy");
        universe.addGalaxy("Tadpole Galaxy");
        universe.addGalaxy("Hoag's Object");
        universe.addGalaxy("Messier 87");
        universe.addGalaxy("Messier 81");
        universe.addGalaxy("Messier 82");
        universe.addGalaxy("NGC 1300");
        universe.addGalaxy("NGC 6744");

        universe.getGalaxies();
    }
}