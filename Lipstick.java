class Lipstick {
		
		static String productName = "Lipstick";
        static String manufacturer = "Global Beauty Group Ltd RM 2914C, 29/F Ho King, 2-16 FA Yuen Street, Hong Kong";
        static String countryOfOrigin = "China";
        static String modelNumber = "SB-CB328";
        static String productDimensions = "4 x 4 x 4 cm";
        static String asin = "B0F7L6K8C1";
        static int itemWeight = 9;
        static String itemDimensions = "40 x 40 x 40 Millimeters";
        static String netQuantity = "9.0 Grams";	
		
		public static void main(String[] args) {

		String productName = "Lipstick";
        String manufacturer = "Global Beauty Group Ltd RM 2914C, 29/F Ho King, 2-16 FA Yuen Street, Hong Kong";
        String countryOfOrigin = "China";
        String modelNumber = "SB-CB328";
        String productDimensions = "4 x 4 x 4 cm";
        String asin = "B0F7L6K8C1";
        int itemWeight = 9;
        String itemDimensions = "40 x 40 x 40 Millimeters";
        String netQuantity = "9.0 Grams";	
		
		System.out.println("Printing Local Variables");
        System.out.println("Product Name: " + productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("Product Dimensions: " + productDimensions);
        System.out.println("ASIN: " + asin);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
		
		System.out.println("Printing static Variables");
        System.out.println("Product Name: " + Lipstick.productName);
        System.out.println("Manufacturer: " + Lipstick.manufacturer);
        System.out.println("Country of Origin: " + Lipstick.countryOfOrigin);
        System.out.println("Item Model Number: " + Lipstick.modelNumber);
        System.out.println("Product Dimensions: " + Lipstick.productDimensions);
        System.out.println("ASIN: " + Lipstick.asin);
        System.out.println("Item Weight: " + Lipstick.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + Lipstick.itemDimensions);
        System.out.println("Net Quantity: " + Lipstick.netQuantity);
    }
}