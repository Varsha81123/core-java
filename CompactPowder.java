class CompactPowder {
	
		static String productName = "High Definition Ultra Fine Matte Compact Loose Powder";
        static String manufacturer = "MARS, MARS-513 DMALL, Netaji Subhash Palace, Pitampura, Delhi - 110242";
        static String packer = "B1-G-001, TITANIUM, AMRAPALI PLATINUM, SECTOR-119, Gautam Buddha Nagar, Uttar Pradesh, 201301";
        static String importer = "Rome India, 5925/26 Basti Harphool Singh, Sadar Thana Road, Delhi - 110032";
        static int itemWeight = 8;
        static String itemDimensions = "7.2 x 7.5 x 2.4 Centimeters";
        static String netQuantity = "8.0 Grams";
		
		public static void main(String[] args) {
			
		String productName = "High Definition Ultra Fine Matte Compact Loose Powder";
        String manufacturer = "MARS, MARS-513 DMALL, Netaji Subhash Palace, Pitampura, Delhi - 110242";
        String packer = "B1-G-001, TITANIUM, AMRAPALI PLATINUM, SECTOR-119, Gautam Buddha Nagar, Uttar Pradesh, 201301";
        String importer = "Rome India, 5925/26 Basti Harphool Singh, Sadar Thana Road, Delhi - 110032";
        int itemWeight = 8;
        String itemDimensions = "7.2 x 7.5 x 2.4 Centimeters";
        String netQuantity = "8.0 Grams";
		
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Packer: " + packer);
        System.out.println("Importer: " + importer);
        System.out.println("Item Weight: " + itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + CompactPowder.productName);
        System.out.println("Manufacturer: " + CompactPowder.manufacturer);
        System.out.println("Packer: " + CompactPowder.packer);
        System.out.println("Importer: " + CompactPowder.importer);
        System.out.println("Item Weight: " + CompactPowder.itemWeight + " g");
        System.out.println("Item Dimensions (LxWxH): " + CompactPowder.itemDimensions);
        System.out.println("Net Quantity: " + CompactPowder.netQuantity);
    }
}