class Powerbank{
	
		static String productName = "20000mAh Fast Charging Powerbank";
        static String modelNumber = "PB2030IN";
        static String colour = "Black";
        static String batteryCapacity = "20000 mAh";
        static String displayFeatures = "Wireless";
        static String packageDimensions = "19.1 x 9.6 x 3.4 cm";
        static int itemWeight = 440;
        static String netQuantity = "1.0 Count";
        static String countryOfOrigin = "India";
        static String boxContents = "Cable, User Manual";
		
		public static void main(String[] args){
			
		String productName = "20000mAh Fast Charging Powerbank";
        String modelNumber = "PB2030IN";
        String colour = "Black";
        String batteryCapacity = "20000 mAh";
        String displayFeatures = "Wireless";
        String packageDimensions = "19.1 x 9.6 x 3.4 cm";
        int itemWeight = 440;
        String netQuantity = "1.0 Count";
        String countryOfOrigin = "India";
        String boxContents = "Cable, User Manual";
		
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("Colour: " + colour);
        System.out.println("Battery Capacity: " + batteryCapacity);
        System.out.println("Display Features: " + displayFeatures);
        System.out.println("Package Dimensions: " + packageDimensions);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("In the Box: " + boxContents);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + Powebank.productName);
        System.out.println("Item Model Number: " + Powebank.modelNumber);
        System.out.println("Colour: " + Powebank.colour);
        System.out.println("Battery Capacity: " + Powebank.batteryCapacity);
        System.out.println("Display Features: " + Powebank.displayFeatures);
        System.out.println("Package Dimensions: " + Powebank.packageDimensions);
        System.out.println("Item Weight: " + Powebank.itemWeight + " g");
        System.out.println("Net Quantity: " + Powebank.netQuantity);
        System.out.println("Country of Origin: " + Powebank.countryOfOrigin);
        System.out.println("In the Box: " + Powebank.boxContents);
    }
}