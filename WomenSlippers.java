class WomenSlippers {
        static String productName = "Women Flat Slippers";
        static String brand = "Bata";
        static String colour = "Black";
        static String size = "7";
        static String material = "Synthetic";
        static double price = 599.0;
    

    public static void main(String[] args) {

        String productName = "Women Flat Slippers";
        String brand = "Bata";
        String colour = "Black";
        String size = "7";
        String material = "Synthetic";
        double price = 599.0;

        System.out.println("Printing local variables"); 
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(colour);
        System.out.println(size);
        System.out.println(material);
        System.out.println(price);
		
		System.out.println("Printing static variables"); 
        System.out.println(WomenSlippers.productName);
        System.out.println(WomenSlippers.brand);
        System.out.println(WomenSlippers.colour);
        System.out.println(WomenSlippers.size);
        System.out.println(WomenSlippers.material);
        System.out.println(WomenSlippers.price);
    }
}