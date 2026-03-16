class ClassmateNotebook{
        
		static String productName = "Classmate Composition Notebooks";
        static String brand = "Classmate";
        static String countryOfOrigin = "India";
        static String modelNumber = "2000261AZ";
        static String colour = "Multi";
        static String material = "Paper";
        static String coverMaterial = "Paper";
        static String ruling = "Ruled";
        static String sheetSize = "A4";
        static String numberOfItems = "4";
		
		
		public static void main(String[] args){
		
		String productName = "Classmate Composition Notebooks";
        String brand = "Classmate";
        String countryOfOrigin = "India";
        String modelNumber = "2000261AZ";
        String colour = "Multi";
        String material = "Paper";
        String coverMaterial = "Paper";
        String ruling = "Ruled";
        String sheetSize = "A4";
        String numberOfItems = "4";

        System.out.println("Printing local variables"); 
		System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Model Number: " + modelNumber);
        System.out.println("Colour: " + colour);
        System.out.println("Material: " + material);
        System.out.println("Cover Material: " + coverMaterial);
        System.out.println("Ruling: " + ruling);
        System.out.println("Sheet Size: " + sheetSize);
        System.out.println("Number of Items: " + numberOfItems);
		
		System.out.println("Printing static variables");
		System.out.println("Product Name: " + ClassmateNotebook.productName);
        System.out.println("Brand: " + ClassmateNotebook.brand);
        System.out.println("Country of Origin: " + ClassmateNotebook.countryOfOrigin);
        System.out.println("Model Number: " + ClassmateNotebook.modelNumber);
        System.out.println("Colour: " + ClassmateNotebook.colour);
        System.out.println("Material: " + ClassmateNotebook.material);
        System.out.println("Cover Material: " + ClassmateNotebook.coverMaterial);
        System.out.println("Ruling: " + ClassmateNotebook.ruling);
        System.out.println("Sheet Size: " + ClassmateNotebook.sheetSize);
        System.out.println("Number of Items: " + ClassmateNotebook.numberOfItems);
    }
}