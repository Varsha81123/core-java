class Laptop {

        static String productName = "Laptop";
        static String brand = "Lenovo";
        static String processor = "Intel i5";
        static String ram = 16;
        static int storage = 512;
        static double price = 60000.0;

    public static void main(String[] args) {

        String productName = "Laptop";
        String brand = "Lenovo";
        String processor = "Intel i5";
        String ram = 16;
        int storage = 512;
        double price = 60000.0;

        System.out.println("Printing local variables");
		System.out.println(productName);
        System.out.println(brand);
        System.out.println(processor);
        System.out.println(ram);
        System.out.println(storage);
        System.out.println(price);
		
		System.out.println("Printing static variables");
		System.out.println(Laptop.productName);
        System.out.println(Laptop.brand);
        System.out.println(Laptop.processor);
        System.out.println(Laptop.ram);
        System.out.println(Laptop.storage);
        System.out.println(Laptop.price);
    }
}