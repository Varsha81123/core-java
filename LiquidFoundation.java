class LiquidFoundation{
		
		static String productName = "MARS High Coverage Liquid Foundation (Shade-01)";
        static String importer = "Rome India, 5925/26 Basti Harphool Singh, Sadar Thana Road, Delhi - 110006";
        static String countryOfOrigin = "China";
        static String modelNumber = "F14-01";
        static String productDimensions = "4.57 x 4.57 x 10.66 cm";
        static String asin = "B0C5TL6KHC";
        static String itemDimensions = "46 x 46 x 107 Millimeters";
        static String netQuantity = "40.0 Milliliters";
		
		public static void main(String[] args){
			
		String productName = "MARS High Coverage Liquid Foundation (Shade-01)";
        String importer = "Rome India, 5925/26 Basti Harphool Singh, Sadar Thana Road, Delhi - 110006";
        String countryOfOrigin = "China";
        String modelNumber = "F14-01";
        String productDimensions = "4.57 x 4.57 x 10.66 cm";
        String asin = "B0C5TL6KHC";
        String itemDimensions = "46 x 46 x 107 Millimeters";
        String netQuantity = "40.0 Milliliters";
		
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Importer: " + importer);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("Product Dimensions: " + productDimensions);
        System.out.println("ASIN: " + asin);
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + LiquidFoundation.productName);
        System.out.println("Importer: " + LiquidFoundation.importer);
        System.out.println("Country of Origin: " + LiquidFoundation.countryOfOrigin);
        System.out.println("Item Model Number: " + LiquidFoundation.modelNumber);
        System.out.println("Product Dimensions: " + LiquidFoundation.productDimensions);
        System.out.println("ASIN: " + LiquidFoundation.asin);
        System.out.println("Item Dimensions (LxWxH): " + LiquidFoundation.itemDimensions);
        System.out.println("Net Quantity: " + LiquidFoundation.netQuantity);
		
		
    }
}