class YogaMat{
    
		static String productName = "Yoga Mat";
        static String brand= "Halohop";
        static String manufacturer= "UN1QUE";
        static String countryOfOrigin= "China";
        static String modelNumber= "W100.X05030214";
        static String asin= "B0CJT4V6RQ";
        static String colour= "Pink";
        static String material= "Thermoplastic Elastomers";
        static double itemWeight= 0.5;
    
	    public static void main(String[] args){
			
		String productName = "Yoga Mat";
        String brand = "Halohop";
        String manufacturer = "UN1QUE";
        String countryOfOrigin = "China";
        String modelNumber = "W100.X05030214";
        String asin = "B0CJT4V6RQ";
        String colour = "Pink";
        String material = "Thermoplastic Elastomers";
        double itemWeight = 0.5;
		
		System.out.println("Printing Local Variables");
		
		System.out.println("Product Name: " + productName);
		System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Item Model Number: " + modelNumber);
        System.out.println("ASIN: " + asin);
        System.out.println("Colour: " + colour);
        System.out.println("Material: " + material);
        System.out.println("Item Weight: " + itemWeight + " kg");
		
		System.out.println("Printing Static Variables");
		
		System.out.println("Product Name is: " + YogaMat.productName);
		System.out.println("Brand is: " + YogaMat.brand);
        System.out.println("Manufacturer is: " + YogaMat.manufacturer);
        System.out.println("Country of Origin is: " + YogaMat.countryOfOrigin);
        System.out.println("Item Model Number is: " + YogaMat.modelNumber);
        System.out.println("ASIN is: " +YogaMat. asin);
        System.out.println("Colour is: " + YogaMat.colour);
        System.out.println("Material is: " + YogaMat.material);
        System.out.println("Item Weight is: " + YogaMat.itemWeight + " kg");
		
		
    }
}