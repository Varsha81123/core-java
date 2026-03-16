class SchoolBag {

        static String productName = "School Backpack";
        static String brand = "Skybags";
        static String colour = "Blue";
        static int capacity = 30;
        static String material = "Polyester";
        static double price = 1500.0;

    public static void main(String[] args) {

        String productName = "School Backpack";
        String brand = "Skybags";
        String colour = "Blue";
        int capacity = 30;
        String material = "Polyester";
        double price = 1500.0;

        System.out.println("Printing local variables");   
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(colour);
        System.out.println(capacity);
        System.out.println(material);
        System.out.println(price);
		
		System.out.println("Printing static variables");   
        System.out.println(SchoolBag.productName);
        System.out.println(SchoolBag.brand);
        System.out.println(SchoolBag.colour);
        System.out.println(SchoolBag.capacity);
        System.out.println(SchoolBag.material);
        System.out.println(SchoolBag.price);
    }
}