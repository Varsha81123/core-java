class BedExecutor{

    public static void main(String[] args) {

        Bed bed = new Bed();

        bed.addBed("Single Bed");
        bed.addBed("Double Bed");
        bed.addBed("Queen Size Bed");
        bed.addBed("King Size Bed");
        bed.addBed("Bunk Bed");
        bed.addBed("Sofa Cum Bed");
        bed.addBed("Folding Bed");
        bed.addBed("Platform Bed");
        bed.addBed("Canopy Bed");
        bed.addBed("Storage Bed");

        System.out.println("----------------");
        bed.getBeds();

        System.out.println("----------------");
        String name = bed.getBedByName("Bunk Bed");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = bed.updateBed("Bunk Bed", "Kids Bunk Bed");
        System.out.println(updated);
        bed.getBeds();

        System.out.println("----------------");
        boolean deleted = bed.deleteBed("Kids Bunk Bed");
        System.out.println(deleted);

        System.out.println("----------------");
        bed.getBeds();
    }
}