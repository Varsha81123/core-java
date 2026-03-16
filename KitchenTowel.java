class KitchenTowel{
    
	    static String productName = "Reusable Kitchen Towel Roll";
        static String manufacturer = "Alka Lifestyles Pvt Ltd";
        static String packer = "Kwick Living (I) Pvt Ltd, Andheri East, Mumbai - 400059";
        static int itemWeight = 299;
        static String itemDimensions = "8 x 8 x 30 Centimeters";
        static String netQuantity = "20 Count";
        static String includedComponents = "Reusable Kitchen Towel Roll";
		
		public static void main(String[] args){
			
		String productName = "Reusable Kitchen Towel Roll";
        String manufacturer = "Alka Lifestyles Pvt Ltd";
        String packer = "Kwick Living (I) Pvt Ltd, Andheri East, Mumbai - 400059";
        int itemWeight = 299;
        String itemDimensions = "8 x 8 x 30 Centimeters";
        String netQuantity = "20 Count";
        String includedComponents = "Reusable Kitchen Towel Roll";
		
		System.out.println("Printing local variables"); 
		System.out.println("Product Name: " + productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Packer: " + packer);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Included Components: " + includedComponents);
		
		System.out.println("Printing static variables"); 
		System.out.println("Product Name: " + KitchenTowel.productName);
        System.out.println("Manufacturer: " + KitchenTowel.manufacturer);
        System.out.println("Packer: " + KitchenTowel.packer);
        System.out.println("Item Weight: " + KitchenTowel.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + KitchenTowel.itemDimensions);
        System.out.println("Net Quantity: " + KitchenTowel.netQuantity);
        System.out.println("Included Components: " + KitchenTowel.includedComponents);
    }
}