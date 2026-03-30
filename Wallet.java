class Wallet {

    String brand;
    String material;
    String color;
    String type;
    String closureType;
    int numberOfCompartments;
    double price;
    int quality;

    // Parameterized Constructor
    Wallet(String brand, String material, String color, String type, String closureType, int numberOfCompartments, double price, int quality) {
        this.brand = brand;
        this.material = material;
        this.color = color;
        this.type = type;
        this.closureType = closureType;
        this.numberOfCompartments = numberOfCompartments;
        this.price = price;
        this.quality = quality;
    }

    // Method to display wallet details
    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Type: " + type);
        System.out.println("Closure Type: " + closureType);
        System.out.println("Number of Compartments: " + numberOfCompartments);
        System.out.println("Price: " + price);
        System.out.println("Quality: " + quality);
    }
}