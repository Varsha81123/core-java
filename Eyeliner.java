class Eyeliner {
	
	    static String productName = "MARS City Stroke Charming Eyes Liquid Eyeliner";
        static String manufacturer = "Zebra Brands Limited, No. 5, 17/F, Strand 50, 50 Bonham Strand, Sheung Wan, Hong Kong";
        static String packer = "MARS Cosmetics Private Limited, 2nd Floor, 3/36, Roop Nagar, Delhi, North Delhi, Delhi, 110007";
        static String importer = "Rome India, 5925/26 Basti Harphool Singh, Sadar Thana Road, Delhi - 110006";
        static String itemDimensions = "12.5 x 0.5 x 0.5 Centimeters";
        static String netQuantity = "1.0 Grams";
        static String bestSellerRank1 = "#1,157 in Beauty";
        static String bestSellerRank2 = "#9 in Eyeliners";
		
		public static void main(String[] args) {
			
		String productName = "MARS City Stroke Charming Eyes Liquid Eyeliner";
        String manufacturer = "Zebra Brands Limited, No. 5, 17/F, Strand 50, 50 Bonham Strand, Sheung Wan, Hong Kong";
        String packer = "MARS Cosmetics Private Limited, 2nd Floor, 3/36, Roop Nagar, Delhi, North Delhi, Delhi, 110007";
        String importer = "Rome India, 5925/26 Basti Harphool Singh, Sadar Thana Road, Delhi - 110006";
        String itemDimensions = "12.5 x 0.5 x 0.5 Centimeters";
        String netQuantity = "1.0 Grams";
        String bestSellerRank1 = "#1,157 in Beauty";
        String bestSellerRank2 = "#9 in Eyeliners";
		
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Packer: " + packer);
        System.out.println("Importer: " + importer);
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Best Sellers Rank: " + bestSellerRank1);
        System.out.println("Best Sellers Rank (Category): " + bestSellerRank2);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + Eyeliner.productName);
        System.out.println("Manufacturer: " + Eyeliner.manufacturer);
        System.out.println("Packer: " + Eyeliner.packer);
        System.out.println("Importer: " + Eyeliner.importer);
        System.out.println("Item Dimensions (LxWxH): " + Eyeliner.itemDimensions);
        System.out.println("Net Quantity: " + Eyeliner.netQuantity);
        System.out.println("Best Sellers Rank: " + Eyeliner.bestSellerRank1);
        System.out.println("Best Sellers Rank (Category): " + Eyeliner.bestSellerRank2);
    }
}