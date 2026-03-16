class MobilePhone {
        static String productName = "Smartphone";
        static String brand = "Samsung";
        static String model = "Galaxy S21";
        static String colour = "Black";
        static String storage = 128;
        static String price = 45000.0;   
    

    public static void main(String[] args) {

        String productName = "Smartphone";
        String brand = "Samsung";
        String model = "Galaxy S21";
        String colour = "Black";
        String storage = 128;
        String price = 45000.0;
		
        System.out.println("Printing local variables"); 
        System.out.println(productName);
        System.out.println(brand);
        System.out.println(model);
        System.out.println(colour);
        System.out.println(storage);
        System.out.println(price);
		
		System.out.println("Printing static variables"); 
        System.out.println(MobilePhone.productName);
        System.out.println(MobilePhone.brand);
        System.out.println(MobilePhone.model);
        System.out.println(MobilePhone.colour);
        System.out.println(MobilePhone.storage);
        System.out.println(MobilePhone.price);
    }
}