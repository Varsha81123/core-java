class IceCreamOneExecutor {
    public static void main(String[] args) {

        IceCream iceCream = new IceCream();
        iceCream.iceCreamId = 1;
        iceCream.brand = "Amul";
        iceCream.price = 50.0;

        Flavour flavour = new Flavour();
        flavour.flavourId = 101;
        flavour.name = "Chocolate";
        flavour.type = "Sweet";

        iceCream.flavour = flavour;

        iceCream.getIceCreamDetails();
    }
}