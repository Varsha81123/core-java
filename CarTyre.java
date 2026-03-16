class CarTyre {

        static productName = "Car Tyre";
        static brand = "MRF";
        static size = "185/65R15";
        static material = "Rubber";
        static warranty = 5;
        static price = 3500.0;
    public static void main(String[] args) {

        productName = "Car Tyre";
        brand = "MRF";
        size = "185/65R15";
        material = "Rubber";
        warranty = 5;
        price = 3500.0;
        
		System.out.println("Printing local variables");
        System.out.println("Product Name:"+productName);
        System.out.println("Brand:"+brand);
        System.out.println("Size:"+size);
        System.out.println("Material:"+material);
        System.out.println("Warranty:"+warranty);
        System.out.println("Price:"+price);
		
		System.out.println("Printing static variables");
		System.out.println("Product Name:"+CarTyre.productName);
        System.out.println("Brand:"+CarTyre.brand);
        System.out.println("Size:"+CarTyre.size);
        System.out.println("Material:"+CarTyre.material);
        System.out.println("Warranty:"+CarTyre.warranty);
        System.out.println("Price:"+CarTyre.price);
		
    }
}