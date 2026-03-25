class ElectricalShopExecutor {
    public static void main(String[] args) {

        ElectricalShop shop = new ElectricalShop();

        shop.addAppliance("Fan");
        shop.addAppliance("TV");
        shop.addAppliance("Refrigerator");
        shop.addAppliance("Washing Machine");
        shop.addAppliance("Mixer");
        shop.addAppliance("Iron Box");
        shop.addAppliance("Heater");
        shop.addAppliance("AC");
        shop.addAppliance("Cooler");
        shop.addAppliance("Microwave");
		shop.addAppliance("wire");
		shop.addAppliance("toster");
		shop.addAppliance("switch");
		shop.addAppliance("ceiling fan");
		shop.addAppliance("table fan");
		shop.addAppliance("lights");
		shop.addAppliance("camera");
		shop.addAppliance("grinder");

        shop.getAppliances();
    }
}