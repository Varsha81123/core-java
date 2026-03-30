class Order {
    int orderId;
    String orderDate;
    String deliveryStatus;
    double taxAmount;
    boolean isGiftWrapped;

    public void getOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Date: " + orderDate);
        System.out.println("Status: " + deliveryStatus);
        System.out.println("Tax: " + taxAmount);
        System.out.println("Gift Wrapped: " + isGiftWrapped);
    }
}