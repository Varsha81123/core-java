class CylinderExecutor {

    public static void main(String[] args) {

        Cylinder cylinder = new Cylinder();

        cylinder.addCylinder("Indane");
        cylinder.addCylinder("Bharat Gas");
        cylinder.addCylinder("HP Gas");
        cylinder.addCylinder("Total Gas");
        cylinder.addCylinder("Shell Gas");
        cylinder.addCylinder("Reliance Gas");
        cylinder.addCylinder("Adani Gas");
        cylinder.addCylinder("Essar Gas");
        cylinder.addCylinder("Gail Gas");
        cylinder.addCylinder("Go Gas");

        System.out.println("----------------");
        cylinder.getCylinders();

        System.out.println("----------------");
        String name = cylinder.getCylinderByName("HP Gas");
        System.out.println(name + " is available");

        System.out.println("----------------");
        boolean updated = cylinder.updateCylinder("HP Gas", "HP Domestic Gas");
        System.out.println(updated);
        cylinder.getCylinders();

        System.out.println("----------------");
        boolean deleted = cylinder.deleteCylinder("HP Domestic Gas");
        System.out.println(deleted);

        System.out.println("----------------");
        cylinder.getCylinders();
    }
}
