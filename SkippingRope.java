class SkippingRope{
		
		static String productName = "Skipping Rope";
        static String brand = "Redify";
        static String manufacturer = "Redify";
        static String packer = "Redify";
        static int itemWeight = 200;
        static String netQuantity = "1 Count";
        static String targetAudience = "Adult";
        static String material = "Alloy Steel";
        static String handleMaterial = "Plastic";
        
		public static void main(String[] args){
			
		String productName = "Skipping Rope";
        String brand = "Redify";
        String manufacturer = "Redify";
        String packer = "Redify";
        int itemWeight = 200;
        String netQuantity = "1 Count";
        String targetAudience = "Adult";
        String material = "Alloy Steel";
        String handleMaterial = "Plastic";
        
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Packer: " + packer);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Target Audience: " + targetAudience);
        System.out.println("Material: " + material);
        System.out.println("Handle Material: " + handleMaterial);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + SkippingRope.productName);
        System.out.println("Brand: " + SkippingRope.brand);
        System.out.println("Manufacturer: " + SkippingRope.manufacturer);
        System.out.println("Packer: " + SkippingRope.packer);
        System.out.println("Item Weight: " + SkippingRope.itemWeight + " g");
        System.out.println("Net Quantity: " + SkippingRope.netQuantity);
        System.out.println("Target Audience: " + SkippingRope.targetAudience);
        System.out.println("Material: " + SkippingRope.material);
        System.out.println("Handle Material: " + SkippingRope.handleMaterial);
        
    }
}