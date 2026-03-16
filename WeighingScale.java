class WeighingScale{
		static String productName="Non Prime";
        static String manufacturer="Made in India";
        static String packer="Packed in India";
        static String importer="Mumbai";
        static int itemWeightKg=2;
        static int itemWeightGm=800;
        static String itemDimensions="30*30*3.3 centimetres";
        static String netQuantity="2 count";
		
		public static void main(String[] args) {
		
		String productName = "Weighing Scale Prime BG";
        String manufacturer = "Boldfit, Made in China";
        String packer = "Packed in China";
        String importer = "Sasvat Omnicare Pvt. Ltd., Bangalore - 560076";
        
        String itemDimensions = "26 x 26 x 2.3 Centimeters";
        String netQuantity = "1 Count";
		
		System.out.println("Product Name: " + productName);
		System.out.println("Product Name is: " + WeighingScale.productName);
		
        System.out.println("Manufacturer: " + manufacturer);
		System.out.println("Manufacturer is: " +  WeighingScale.manufacturer);
		
        System.out.println("Packer: " + packer);
		System.out.println("Packer is: " + WeighingScale.packer);
		
        System.out.println("Importer: " + importer);
		System.out.println("Importer is: " + WeighingScale.importer);
		
        System.out.println("Item Dimensions (LxWxH): " + itemDimensions);
		System.out.println("Item Dimensions (LxWxH) is: " + WeighingScale.itemDimensions);
		
        System.out.println("Net Quantity: " + netQuantity);
		System.out.println("Net Quantity is: " + WeighingScale.netQuantity);
    }
}
