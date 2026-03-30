class Door {
    String doorMaterial;
    double height;
    double width;
    String color;
    Lock lock;

    public void getDoorDetails() {
        System.out.println("Material: " + doorMaterial);
        System.out.println("Height: " + height);
        System.out.println("Width: " + width);
        System.out.println("Color: " + color);
        lock.getLockDetails();
    }
}