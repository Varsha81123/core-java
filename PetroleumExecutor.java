class PetroleumExecutor{

    public static void main(String[] args) {

        Petroleum petroleum = new Petroleum();

        petroleum.addPetroleum("Petrol");
        petroleum.addPetroleum("Diesel");
        petroleum.addPetroleum("Kerosene");
        petroleum.addPetroleum("LPG");
        petroleum.addPetroleum("CNG");
        petroleum.addPetroleum("Aviation Fuel");
        petroleum.addPetroleum("Bitumen");
        petroleum.addPetroleum("Lubricating Oil");
        petroleum.addPetroleum("Paraffin Wax");
        petroleum.addPetroleum("Naphtha");

        System.out.println("----------------");
        petroleum.getPetroleums();

        System.out.println("----------------");
        String name = petroleum.getPetroleumByName("Diesel");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = petroleum.updatePetroleum("Diesel", "Bio Diesel");
        System.out.println(updated);
        petroleum.getPetroleums();

        System.out.println("----------------");
        boolean deleted = petroleum.deletePetroleum("Bio Diesel");
        System.out.println(deleted);

        System.out.println("----------------");
        petroleum.getPetroleums();
    }
}