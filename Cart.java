class Cart {
    int itemId;
    int quantity;
    double itemPrice;
    String couponCode;
    Order order;

    public void getCartDetails() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: " + itemPrice);
        System.out.println("Coupon: " + couponCode);
        order.getOrderDetails();
    }
}