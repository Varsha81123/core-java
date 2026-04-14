class IceCreamThreeExecutor {
    public static void main(String[] args) {

        Flavour flavour = new Flavour();
        flavour.flavourId = 103;
        flavour.name = "Strawberry";
        flavour.type = "Fruit";

        IceCream iceCream = new IceCream(3, "Arun", 70.0, flavour);

        iceCream.getIceCreamDetails();
    }
}