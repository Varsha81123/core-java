class VaccumCleaner{
    
        static String productName = "High Power Car Vacuum Cleaner with HEPA Filter";
        static String brand = "Bergmann";
        static String modelName = "Stunner";
        static int itemWeightKg = 1;
        static int itemWeightGm = 110;
        static String netQuantity = "1 Count";
        static String colour = "Black Gold";
        static String capacity = "2.5 Litres";
        static String power = "150 Watts";
        
	    public static void main(String[] args){
			
		String productName = "High Power Car Vacuum Cleaner with HEPA Filter";
        String brand = "Bergmann";
        String modelName = "Stunner";
        int itemWeightKg = 1;
        int itemWeightGm = 110;
        String netQuantity = "1 Count";
        String colour = "Black Gold";
        String capacity = "2.5 Litres";
        String power = "150 Watts";
        
		System.out.println("Printing Local Variables");
		System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Model Name: " + modelName);
        System.out.println("Item Weight: " + itemWeightKg + " kg " + itemWeightGm + " g");
        System.out.println("Net Quantity: " + netQuantity);
        System.out.println("Colour: " + colour);
        System.out.println("Capacity: " + capacity);
        System.out.println("Power: " + power);
		
		System.out.println("Printing static Variables");
		System.out.println("Product Name: " + VaccumCleaner.productName);
        System.out.println("Brand: " + VaccumCleaner.brand);
        System.out.println("Model Name: " + VaccumCleaner.modelName);
        System.out.println("Item Weight: " + VaccumCleaner.itemWeightKg + " kg " + VaccumCleaner.itemWeightGm + " g");
        System.out.println("Net Quantity: " + VaccumCleaner.netQuantity);
        System.out.println("Colour: " + VaccumCleaner.colour);
        System.out.println("Capacity: " + VaccumCleaner.capacity);
        System.out.println("Power: " + VaccumCleaner.power);
        
    }
}