class BodyLotion{
	
        static String productName = "Nourishing Body Milk Lotion";
        static String countryOfOrigin = "India";
        static String modelNumber = "85781-09815-37";
        static String productDimensions = "4.4 x 2.9 x 14.9 cm";
        static String asin = "B07VKM2HR5";
        static int itemWeight = 600;
        static String itemDimensions = "44 x 29 x 149 Millimeters";
        static String netQuantity = "600.0 Milliliters";
        static String includedComponents = "Body Lotion";
        
		public static void main(String[] args){
			
	    String productName = "Nourishing Body Milk Lotion";
        String countryOfOrigin = "India";
        String modelNumber = "85781-09815-37";
        String productDimensions = "4.4 x 2.9 x 14.9 cm";
        String asin = "B07VKM2HR5";
        int itemWeight = 600;
        String itemDimensions = "44 x 29 x 149 Millimeters";
        String netQuantity = "600.0 Milliliters";
        String includedComponents = "Body Lotion";

        System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("Product Dimensions: " + productDimensions);
        System.out.println("ASIN: " + asin);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Included Components: " + includedComponents);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + BodyLotion.productName);
        System.out.println("Country of Origin: " + BodyLotion.countryOfOrigin);
        System.out.println("Item Model Number: " + BodyLotion.modelNumber);
        System.out.println("Product Dimensions: " + BodyLotion.productDimensions);
        System.out.println("ASIN: " + BodyLotion.asin);
        System.out.println("Item Weight: " + BodyLotion.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + BodyLotion.itemDimensions);
        System.out.println("Net Quantity: " + BodyLotion.netQuantity);
        System.out.println("Included Components: " + BodyLotion.includedComponents);
    }
}