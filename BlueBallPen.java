class BlueBallPen{
	
		static String productName = "Hauser Blue Ball Pen";
        static String brand = "Hauser";
        static String countryOfOrigin = "India";
        static String modelNumber = "HSXO10BL";
        static String colour = "Blue";
        static String material = "Plastic";
        static String pointType = "Fine";
        static String lineSize = "0.5 mm";
        static String inkColour = "Blue";
        static String gripType = "Ribbed";
        static String netQuantity = "10 Count";
		
		public static void main(String[] args){
			
	    String productName = "Hauser Blue Ball Pen";
        String brand = "Hauser";
        String countryOfOrigin = "India";
        String modelNumber = "HSXO10BL";
        String colour = "Blue";
        String material = "Plastic";
        String pointType = "Fine";
        String lineSize = "0.5 mm";
        String inkColour = "Blue";
        String gripType = "Ribbed";
        String netQuantity = "10 Count";
       
		System.out.println("Printing Local Variables");	
		System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Model Number: " + modelNumber);
        System.out.println("Colour: " + colour);
        System.out.println("Material: " + material);
        System.out.println("Point Type: " + pointType);
        System.out.println("Line Size: " + lineSize);
        System.out.println("Ink Colour: " + inkColour);
        System.out.println("Grip Type: " + gripType);
        System.out.println("Net Quantity: " + netQuantity);
		
		System.out.println("Printing Static Variables");
		System.out.println("Product Name: " + BlueBallPen.productName);
        System.out.println("Brand: " + BlueBallPen.brand);
        System.out.println("Country of Origin: " + BlueBallPen.countryOfOrigin);
        System.out.println("Model Number: " + BlueBallPen.modelNumber);
        System.out.println("Colour: " + BlueBallPen.colour);
        System.out.println("Material: " + BlueBallPen.material);
        System.out.println("Point Type: " + BlueBallPen.pointType);
        System.out.println("Line Size: " + BlueBallPen.lineSize);
        System.out.println("Ink Colour: " + BlueBallPen.inkColour);
        System.out.println("Grip Type: " + BlueBallPen.gripType);
        System.out.println("Net Quantity: " + BlueBallPen.netQuantity);
        
    }
}