class GirlsDress {

    static String productName = "Girls Party Dress";
    static String brand = "Hopscotch";
    static String colour = "Red";
    static String size = "M";
    static String material = "Cotton";
    static double price = 999.0;

    public static void main(String[] args) {

       String productName = "Girls Party Dress";
       String brand = "Hopscotch";
       String colour = "Red";
       String size = "M";
       String material = "Cotton";
       String price = 999.0;

        System.out.println("Printing Local Variables");	
        System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Colour: " + colour);
        System.out.println("Size: " + size);
        System.out.println("Material: " + material);
        System.out.println("Price: " + price);
		
		System.out.println("Printing static Variables");	
        System.out.println("Product Name: " + GirlsDress.productName);
        System.out.println("Brand: " + GirlsDress.brand);
        System.out.println("Colour: " + GirlsDress.colour);
        System.out.println("Size: " + GirlsDress.size);
        System.out.println("Material: " + GirlsDress.material);
        System.out.println("Price: " + GirlsDress.price);
    }
}