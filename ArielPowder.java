class ArielPowder{
	
	    static String productName = "Ariel Detergent Powder";
        static String manufacturer = "Procter & Gamble, Procter & Gamble Plaza, Cardinal Gracious Road, Chakala, Andheri East, Mumbai, Maharashtra 400099";
        static String packer = "Procter & Gamble, Andheri East, Mumbai, Maharashtra 400099";
        static int itemWeightKg = 6;
        static int itemWeightGm = 540;
        static String itemDimensions = "25.2 x 16.2 x 32.5 Centimeters";
        static String netQuantity = "5800.0 Grams";
        static String includedComponents = "Ariel Detergent";
	
        public static void main(String[] args){
		
		String productName = "Ariel Detergent Powder";
        String manufacturer = "Procter & Gamble, Procter & Gamble Plaza, Cardinal Gracious Road, Chakala, Andheri East, Mumbai, Maharashtra 400099";
        String packer = "Procter & Gamble, Andheri East, Mumbai, Maharashtra 400099";
        int itemWeightKg = 6;
        int itemWeightGm = 540;
        String itemDimensions = "25.2 x 16.2 x 32.5 Centimeters";
        String netQuantity = "5800.0 Grams";
        String includedComponents = "Ariel Detergent";
		
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Packer: " + packer);
        System.out.println("Item Weight: " + itemWeightKg + " kg " + itemWeightGm + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Included Components: " + includedComponents);
		
		System.out.println("Printing Static Variables");
		System.out.println("Product Name: " + ArielPowder.productName);
        System.out.println("Manufacturer: " + ArielPowder.manufacturer);
        System.out.println("Packer: " + ArielPowder.packer);
        System.out.println("Item Weight: " + ArielPowder.itemWeightKg + " kg " + ArielPowder.itemWeightGm + " g");
        System.out.println("Item Dimensions (LxWxH): " + ArielPowder.itemDimensions);
        System.out.println("Net Quantity: " + ArielPowder.netQuantity);
        System.out.println("Included Components: " + ArielPowder.includedComponents);
		
		
    }
}