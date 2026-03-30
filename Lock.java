class Lock {
    int lockId;
    String material;
    String keyType;
    double price;
    boolean isSmartLock;

    public void getLockDetails() {
        System.out.println("Lock ID: " + lockId);
        System.out.println("Material: " + material);
        System.out.println("Key: " + keyType);
        System.out.println("Price: " + price);
        System.out.println("Smart: " + isSmartLock);
    }
}