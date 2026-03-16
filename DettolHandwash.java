class DettolHandwash{
		
	    static String productName = "Dettol Foaming Hand Wash";
        static String countryOfOrigin = "India";
        static String modelNumber = "CB3323934PO2";
        static String productDimensions = "9 x 10 x 18 cm";
        static String asin = "B0FDX1R6FC";
        static int itemWeight = 500;
        static String itemDimensions = "9 x 10 x 18 Centimeters";
        static String netQuantity = "500.0 Milliliters";
		
		public static void main(String[] args){
		
		String productName = "Dettol Foaming Hand Wash";
        String countryOfOrigin = "India";
        String modelNumber = "CB3323934PO2";
        String productDimensions = "9 x 10 x 18 cm";
        String asin = "B0FDX1R6FC";
        int itemWeight = 500;
        String itemDimensions = "9 x 10 x 18 Centimeters";
        String netQuantity = "500.0 Milliliters";

        System.out.println("Printing local variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("Product Dimensions: " + productDimensions);
        System.out.println("ASIN: " + asin);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
		
		System.out.println("Printing static variables");
		System.out.println("Product Name: " + DettolHandwash.productName);
        System.out.println("Country of Origin: " + DettolHandwash.countryOfOrigin);
        System.out.println("Item Model Number: " + DettolHandwash.modelNumber);
        System.out.println("Product Dimensions: " + DettolHandwash.productDimensions);
        System.out.println("ASIN: " + DettolHandwash.asin);
        System.out.println("Item Weight: " + DettolHandwash.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + DettolHandwash.itemDimensions);
        System.out.println("Net Quantity: " + DettolHandwash.netQuantity);
    }
}