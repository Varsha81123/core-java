class WaterBottle {
        static String productName = "Water Bottle";
        static String brand = "Milton";
        static String colour = "Silver";
        static int capacity = 1000;
        static String material = "Steel";
        static double price = 499.0;
    
    public static void main(String[] args) {

        String productName = "Water Bottle";
        String brand = "Milton";
        String colour = "Silver";
        int capacity = 1000;
        String material = "Steel";
        double price = 499.0;

        System.out.println("Printing local variables");   
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(colour);
        System.out.println(capacity);
        System.out.println(material);
        System.out.println(price);
		
		System.out.println("Printing static variables");   
        System.out.println(WatterBottle.productName);
        System.out.println(WatterBottle.brand);
        System.out.println(WatterBottle.colour);
        System.out.println(WatterBottle.capacity);
        System.out.println(WatterBottle.material);
        System.out.println(WatterBottle.price);
    }
}