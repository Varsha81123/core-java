class SonataWatch{
	
		static String productName = "Sonata Analog Watch NR8976YL02W";
        static String brand = "Sonata";
        static String manufacturer = "Sonata";
        static String modelNumber = "NR8976YL02W";
        static String modelName = "NR8976YL02W";
        static String productDimensions = "15.09 x 9.91 x 0.2 cm";
        static int itemWeight = 50;
        static String displayType = "Analog";
        static String powerSource = "Battery Powered";
        
		
		public static void main(String[] args){
			
		String productName = "Sonata Analog Watch NR8976YL02W";
        String brand = "Sonata";
        String manufacturer = "Sonata";
        String modelNumber = "NR8976YL02W";
        String modelName = "NR8976YL02W";
        String productDimensions = "15.09 x 9.91 x 0.2 cm";
        int itemWeight = 50;
        String displayType = "Analog";
        String powerSource = "Battery Powered";
        
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Model Number: " + modelNumber);
        System.out.println("Model Name: " + modelName);
        System.out.println("Product Dimensions: " + productDimensions);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Display Type: " + displayType);
        System.out.println("Power Source: " + powerSource);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + SonataWatch.productName);
        System.out.println("Brand: " + SonataWatch.brand);
        System.out.println("Manufacturer: " + SonataWatch.manufacturer);
        System.out.println("Model Number: " + SonataWatch.modelNumber);
        System.out.println("Model Name: " + SonataWatch.modelName);
        System.out.println("Product Dimensions: " + SonataWatch.productDimensions);
        System.out.println("Item Weight: " + SonataWatch.itemWeight + " g");
        System.out.println("Display Type: " + SonataWatch.displayType);
        System.out.println("Power Source: " + SonataWatch.powerSource);
        
    }
}