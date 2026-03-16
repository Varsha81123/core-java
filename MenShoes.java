class MenShoes {
    
	    static String productName = "Men Running Shoes";
        static String brand = "Puma";
        static String colour = "Blue";
        static String size = "9";
        static String material = "Mesh";
        static double price = 2499.0;
    

    public static void main(String[] args) {

        String productName = "Men Running Shoes";
        String brand = "Puma";
        String colour = "Blue";
        String size = "9";
        String material = "Mesh";
        double price = 2499.0;

        System.out.println("Printing local variables"); 
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(colour);
        System.out.println(size);
        System.out.println(material);
        System.out.println(price);
		
		System.out.println("Printing static variables"); 
        System.out.println(MenShoes.productName);
        System.out.println(MenShoes.brand);
        System.out.println(MenShoes.colour);
        System.out.println(MenShoes.size);
        System.out.println(MenShoes.material);
        System.out.println(MenShoes.price);
		
		}
}