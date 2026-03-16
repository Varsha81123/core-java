class Helmet {
	
        static String productName = "Bike Helmet";
        static String brand = "Steelbird";
        static String colour = "Black";
        static String size = "L";
        static String material = "ABS Plastic";
        static String price = 1200.0;
    

    public static void main(String[] args) {

        String productName = "Bike Helmet";
        String brand = "Steelbird";
        String colour = "Black";
        String size = "L";
        String material = "ABS Plastic";
        String price = 1200.0;

        System.out.println("Printing local variables");
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(colour);
        System.out.println(size);
        System.out.println(material);
        System.out.println(price);
		
		System.out.println("Printing static variables");
        System.out.println(Helmet.productName);
        System.out.println(Helmet.brand);
        System.out.println(Helmet.colour);
        System.out.println(Helmet.size);
        System.out.println(Helmet.material);
        System.out.println(Helmet.price);
		
		
    }
	
}