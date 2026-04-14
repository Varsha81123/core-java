class IceCreamTwoExecutor {
    public static void main(String[] args) {

        IceCream iceCream = new IceCream();
        iceCream.iceCreamId = 2;
        iceCream.brand = "Kwality Walls";
        iceCream.price = 60.0;

        Flavour flavour = new Flavour();
        flavour.flavourId = 102;
        flavour.name = "Vanilla";
        flavour.type = "Classic";

        boolean created = iceCream.createFlavour(flavour);
        System.out.println(created);

        iceCream.getIceCreamDetails();
    }
}