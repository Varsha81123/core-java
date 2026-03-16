public class GuessSideBag{
    
        static String productName = "GUESS Originals Nylon Utility Side Bag (Nylon Logo Shoulder Bag)";
        static String brand = "GUESS";
        static String manufacturer = "GUESS, Inc.";
        static String countryOfOrigin = "China";
        static String modelNumber = "M3GZ33W7XD0-G5A7";
        static String color = "Red (Corvette)";
        static String material = "100% Polyamide (Nylon)";
        static String strapType = "Removable, Adjustable Shoulder Strap";
        static String dimensions = "16 x 5 x 19 cm";
        
		public static void main(String[] args){
			
		String productName = "GUESS Originals Nylon Utility Side Bag (Nylon Logo Shoulder Bag)";
        String brand = "GUESS";
        String manufacturer = "GUESS, Inc.";
        String countryOfOrigin = "China";
        String modelNumber = "M3GZ33W7XD0-G5A7";
        String color = "Red (Corvette)";
        String material = "100% Polyamide (Nylon)";
        String strapType = "Removable, Adjustable Shoulder Strap";
        String dimensions = "16 x 5 x 19 cm";
        
		System.out.println("Printing local variables"); 
		System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Model Number: " + modelNumber);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("Strap/Handle: " + strapType);
        System.out.println("Dimensions (W x D x H): " + dimensions);
		
		System.out.println("Printing static variables"); 
		System.out.println("Product Name: " + GuessSideBag.productName);
        System.out.println("Brand: " + GuessSideBag.brand);
        System.out.println("Manufacturer: " + GuessSideBag.manufacturer);
        System.out.println("Country of Origin: " + GuessSideBag.countryOfOrigin);
        System.out.println("Model Number: " + GuessSideBag.modelNumber);
        System.out.println("Color: " + GuessSideBag.color);
        System.out.println("Material: " + GuessSideBag.material);
        System.out.println("Strap/Handle: " + GuessSideBag.strapType);
        System.out.println("Dimensions (W x D x H): " + GuessSideBag.dimensions);
       
    }
}