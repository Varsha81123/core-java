class KettleExecutor {

    public static void main(String[] args) {

        Kettle kettle = new Kettle();

        kettle.addKettle("Electric Kettle");
        kettle.addKettle("Stainless Steel Kettle");
        kettle.addKettle("Glass Kettle");
        kettle.addKettle("Travel Kettle");
        kettle.addKettle("Cordless Kettle");
        kettle.addKettle("Tea Kettle");
        kettle.addKettle("Whistling Kettle");
        kettle.addKettle("Smart Kettle");
        kettle.addKettle("Mini Kettle");
        kettle.addKettle("Induction Kettle");

        System.out.println("----------------");
        kettle.getKettles();

        System.out.println("----------------");
        String name = kettle.getKettleByName("Tea Kettle");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = kettle.updateKettle("Tea Kettle", "Classic Tea Kettle");
        System.out.println(updated);
        kettle.getKettles();

        System.out.println("----------------");
        boolean deleted = kettle.deleteKettle("Classic Tea Kettle");
        System.out.println(deleted);

        System.out.println("----------------");
        kettle.getKettles();
    }
}