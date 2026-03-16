class PearsSoap{
	
	    static String productName = "Pears Soap Pack";
        static String manufacturer = "Hindustan Unilever Ltd";
        static String countryOfOrigin = "India";
        static String modelNumber = "8901030665073";
        static String productDimensions = "8.4 x 14 x 6.4 cm";
        static String asin = "B0744K8LWY";
        static int itemWeight = 375;
        static String itemDimensions = "8.4 x 14 x 6.4 Centimeters";
        static String netQuantity = "625.0 Grams";
        static String includedComponents = "Five soaps";
		
		public static void main(String[] args){
			
		String productName = "Pears Soap Pack";
        String manufacturer = "Hindustan Unilever Ltd";
        String countryOfOrigin = "India";
        String modelNumber = "8901030665073";
        String productDimensions = "8.4 x 14 x 6.4 cm";
        String asin = "B0744K8LWY";
        int itemWeight = 375;
        String itemDimensions = "8.4 x 14 x 6.4 Centimeters";
        String netQuantity = "625.0 Grams";
        String includedComponents = "Five soaps";
		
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
        System.out.println("Included Components: " + includedComponents);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + PearsSoap.productName);
        System.out.println("Manufacturer: " + PearsSoap.manufacturer);
        System.out.println("Country of Origin: " + PearsSoap.countryOfOrigin);
        System.out.println("Item Model Number: " + PearsSoap.modelNumber);
        System.out.println("Product Dimensions: " + PearsSoap.productDimensions);
        System.out.println("ASIN: " + PearsSoap.asin);
        System.out.println("Item Weight: " + PearsSoap.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + PearsSoap.itemDimensions);
        System.out.println("Net Quantity: " + PearsSoap.netQuantity);
        System.out.println("Included Components: " + PearsSoap.includedComponents);
    }
}