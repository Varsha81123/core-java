class Badminton{
	
	    static String productName = "Badminton Shuttlecock";
        static String manufacturer = "Sunrise Sports Pvt Ltd, New Delhi";
        static String packer = "Sunrise Sports Pvt Ltd, Jasola, New Delhi";
        static String importer = "Sunrise Sports Pvt Ltd, New Delhi";
        static int itemWeight = 80;
        static String itemDimensions = "40 x 25 x 25 Centimeters";
        static String netQuantity = "6 Count";
        static String includedComponents = "1 Tube Badminton Shuttlecock";
    
	public static void main(String[] args){
		
		 productName = "Badmint";
        String manufacturer = "Sunrise Sports Pvt Ltd, New Delhi";
        String packer = "Sunrise Sports Pvt Ltd, Jasola, New Delhi";
        String importer = "Sunrise Sports Pvt Ltd, New Delhi";
        int itemWeight = 80;
        String itemDimensions = "40 x 25 x 25 Centimeters";
        String netQuantity = "6 Count";
        String includedComponents = "1 Tube Badminton Shuttlecock";
         
		System.out.println("Printing local variables");
		System.out.println("Product Name: " + Badminton.productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Packer: " + packer);
        System.out.println("Importer: " + importer);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Included Components: " + includedComponents);
		
		System.out.println("Printing static variables");
		System.out.println("Product Name: " + Badminton.productName);
        System.out.println("Manufacturer: " + Badminton.manufacturer);
        System.out.println("Packer: " + Badminton.packer);
        System.out.println("Importer: " + Badminton.importer);
        System.out.println("Item Weight: " + Badminton.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + Badminton.itemDimensions);
        System.out.println("Net Quantity: " + Badminton.netQuantity);
        System.out.println("Included Components: " + Badminton.includedComponents);
    }
}