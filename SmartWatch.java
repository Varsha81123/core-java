class SmartWatch {
        static String productName = "Smart Watch";
        static String brand = "Boat";
        static String colour = "Black";
        static String displayType = "AMOLED";
        static int batteryLife = 7;
        static double price = 1999.0;
    

    public static void main(String[] args) {

        String productName = "Smart Watch";
        String brand = "Boat";
        String colour = "Black";
        String displayType = "AMOLED";
        int batteryLife = 7;
        double price = 1999.0;

        System.out.println("Printing local variables");   
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(colour);
        System.out.println(displayType);
        System.out.println(batteryLife);
        System.out.println(price);
		
		System.out.println("Printing static variables");   
        System.out.println(SmartWatch.productName);
        System.out.println(SmartWatch.brand);
        System.out.println(SmartWatch.colour);
        System.out.println(SmartWatch.displayType);
        System.out.println(SmartWatch.batteryLife);
        System.out.println(SmartWatch.price);
    }
}