class Adaptor{
	  
	    static String productName = "Samsung Fast Charging Travel Adaptor";
        static String manufacturer = "Samsung";
        static String modelNumber = "EP-T2510N";
        static String colour = "White";
        static String connectivity = "USB";
        static double itemWeight = 79.1;
        static String netQuantity = "1 Count";
        static String boxContents = "1 Charging Power Adaptor without Cable";
    
	public static void main(String[] args){

        String productName = "Samsung Fast Charging Travel Adaptor";
        String manufacturer = "Samsung";
        String modelNumber = "EP-T2510N";
        String colour = "White";
        String connectivity = "USB";
        double itemWeight = 79.1;
        String netQuantity = "1 Count";
        String boxContents = "1 Charging Power Adaptor without Cable";
		
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("Colour: " + colour);
        System.out.println("Connectivity: " + connectivity);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("In the Box: " + boxContents);
		
		System.out.println("Printing Static Variables");
		System.out.println("Product Name: " +Adaptor.productName);
        System.out.println("Manufacturer: " + Adaptor.manufacturer);
        System.out.println("Item Model Number: " + Adaptor.modelNumber);
        System.out.println("Colour: " + Adaptor.colour);
        System.out.println("Connectivity: " + Adaptor.connectivity);
        System.out.println("Item Weight: " + Adaptor.itemWeight + " g");
        System.out.println("Net Quantity: " + Adaptor.netQuantity);
        System.out.println("In the Box: " + Adaptor.boxContents);
    }
}