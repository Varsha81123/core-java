class SteelExecutor{

    public static void main(String[] args) {

        Steel steel = new Steel();

        steel.addSteel("Carbon Steel");
        steel.addSteel("Alloy Steel");
        steel.addSteel("Stainless Steel");
        steel.addSteel("Tool Steel");
        steel.addSteel("Mild Steel");
        steel.addSteel("High Speed Steel");
        steel.addSteel("Spring Steel");
        steel.addSteel("Galvanized Steel");
        steel.addSteel("Structural Steel");
        steel.addSteel("Weathering Steel");

        System.out.println("----------------");
        steel.getSteels();

        System.out.println("----------------");
        String name = steel.getSteelByName("Mild Steel");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = steel.updateSteel("Mild Steel", "Low Carbon Steel");
        System.out.println(updated);
        steel.getSteels();

        System.out.println("----------------");
        boolean deleted = steel.deleteSteel("Low Carbon Steel");
        System.out.println(deleted);

        System.out.println("----------------");
        steel.getSteels();
    }
}