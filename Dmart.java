class Dmart {
    static String productNames[] = {
        "Rice", "Wheat Flour", "Sugar", "Cooking Oil",
        "Soap", "Shampoo", "Toothpaste", "Biscuits",
        "Cold Drinks", "Snacks"
    };

    public static void getProductNames() {
        System.out.println("Invoking method getProductNames");
        for(String product : productNames) {
            System.out.println(product);
        }
        System.out.println("End of getProductNames");
    }
}