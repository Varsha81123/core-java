class CartExecutor {
    public static void main(String[] args) {
        Order order1 = new Order();
        order1.orderId = 5001; order1.orderDate = "2026-03-01"; order1.deliveryStatus = "Delivered"; order1.taxAmount = 45.0; order1.isGiftWrapped = true;
        Cart cart1 = new Cart();
        cart1.itemId = 101; cart1.quantity = 2; cart1.itemPrice = 999.0; cart1.couponCode = "SAVE10"; cart1.order = order1;
        cart1.getCartDetails(); System.out.println("----------------");

        Order order2 = new Order();
        order2.orderId = 5002; order2.orderDate = "2026-03-02"; order2.deliveryStatus = "Pending"; order2.taxAmount = 12.5; order2.isGiftWrapped = false;
        Cart cart2 = new Cart();
        cart2.itemId = 102; cart2.quantity = 1; cart2.itemPrice = 250.0; cart2.couponCode = "FIRST50"; cart2.order = order2;
        cart2.getCartDetails(); System.out.println("----------------");

        Order order3 = new Order();
        order3.orderId = 5003; order3.orderDate = "2026-03-03"; order3.deliveryStatus = "Shipped"; order3.taxAmount = 150.0; order3.isGiftWrapped = true;
        Cart cart3 = new Cart();
        cart3.itemId = 103; cart3.quantity = 5; cart3.itemPrice = 3000.0; cart3.couponCode = "BULK20"; cart3.order = order3;
        cart3.getCartDetails(); System.out.println("----------------");

        Order order4 = new Order();
        order4.orderId = 5004; order4.orderDate = "2026-03-04"; order4.deliveryStatus = "Cancelled"; order4.taxAmount = 0.0; order4.isGiftWrapped = false;
        Cart cart4 = new Cart();
        cart4.itemId = 104; cart4.quantity = 1; cart4.itemPrice = 1200.0; cart4.couponCode = "NONE"; cart4.order = order4;
        cart4.getCartDetails(); System.out.println("----------------");

        Order order5 = new Order();
        order5.orderId = 5005; order5.orderDate = "2026-03-05"; order5.deliveryStatus = "Processing"; order5.taxAmount = 88.2; order5.isGiftWrapped = true;
        Cart cart5 = new Cart();
        cart5.itemId = 105; cart5.quantity = 3; cart5.itemPrice = 1800.0; cart5.couponCode = "FESTIVE"; cart5.order = order5;
        cart5.getCartDetails(); System.out.println("----------------");

        Order order6 = new Order();
        order6.orderId = 5006; order6.orderDate = "2026-03-06"; order6.deliveryStatus = "Delivered"; order6.taxAmount = 25.0; order6.isGiftWrapped = false;
        Cart cart6 = new Cart();
        cart6.itemId = 106; cart6.quantity = 10; cart6.itemPrice = 150.0; cart6.couponCode = "CHEAP"; cart6.order = order6;
        cart6.getCartDetails(); System.out.println("----------------");

        Order order7 = new Order();
        order7.orderId = 5007; order7.orderDate = "2026-03-07"; order7.deliveryStatus = "Shipped"; order7.taxAmount = 210.0; order7.isGiftWrapped = true;
        Cart cart7 = new Cart();
        cart7.itemId = 107; cart7.quantity = 1; cart7.itemPrice = 5500.0; cart7.couponCode = "LUXURY"; cart7.order = order7;
        cart7.getCartDetails(); System.out.println("----------------");

        Order order8 = new Order();
        order8.orderId = 5008; order8.orderDate = "2026-03-08"; order8.deliveryStatus = "Pending"; order8.taxAmount = 30.5; order8.isGiftWrapped = false;
        Cart cart8 = new Cart();
        cart8.itemId = 108; cart8.quantity = 2; cart8.itemPrice = 600.0; cart8.couponCode = "BOGO"; cart8.order = order8;
        cart8.getCartDetails(); System.out.println("----------------");

        Order order9 = new Order();
        order9.orderId = 5009; order9.orderDate = "2026-03-09"; order9.deliveryStatus = "Delivered"; order9.taxAmount = 18.0; order9.isGiftWrapped = false;
        Cart cart9 = new Cart();
        cart9.itemId = 109; cart9.quantity = 4; cart9.itemPrice = 400.0; cart9.couponCode = "DAILY"; cart9.order = order9;
        cart9.getCartDetails(); System.out.println("----------------");

        Order order10 = new Order();
        order10.orderId = 5010; order10.orderDate = "2026-03-10"; order10.deliveryStatus = "Processing"; order10.taxAmount = 120.0; order10.isGiftWrapped = true;
        Cart cart10 = new Cart();
        cart10.itemId = 110; cart10.quantity = 1; cart10.itemPrice = 2400.0; cart10.couponCode = "SPRING"; cart10.order = order10;
        cart10.getCartDetails(); System.out.println("----------------");

        Order order11 = new Order();
        order11.orderId = 5011; order11.orderDate = "2026-03-11"; order11.deliveryStatus = "Delivered"; order11.taxAmount = 66.0; order11.isGiftWrapped = false;
        Cart cart11 = new Cart();
        cart11.itemId = 111; cart11.quantity = 3; cart11.itemPrice = 1100.0; cart11.couponCode = "OFFER11"; cart11.order = order11;
        cart11.getCartDetails(); System.out.println("----------------");

        Order order12 = new Order();
        order12.orderId = 5012; order12.orderDate = "2026-03-12"; order12.deliveryStatus = "Shipped"; order12.taxAmount = 42.0; order12.isGiftWrapped = true;
        Cart cart12 = new Cart();
        cart12.itemId = 112; cart12.quantity = 2; cart12.itemPrice = 850.0; cart12.couponCode = "MARCH"; cart12.order = order12;
        cart12.getCartDetails(); System.out.println("----------------");

        Order order13 = new Order();
        order13.orderId = 5013; order13.orderDate = "2026-03-13"; order13.deliveryStatus = "Pending"; order13.taxAmount = 9.0; order13.isGiftWrapped = false;
        Cart cart13 = new Cart();
        cart13.itemId = 113; cart13.quantity = 1; cart13.itemPrice = 199.0; cart13.couponCode = "LUCKY13"; cart13.order = order13;
        cart13.getCartDetails(); System.out.println("----------------");

        Order order14 = new Order();
        order14.orderId = 5014; order14.orderDate = "2026-03-14"; order14.deliveryStatus = "Delivered"; order14.taxAmount = 55.5; order14.isGiftWrapped = true;
        Cart cart14 = new Cart();
        cart14.itemId = 114; cart14.quantity = 6; cart14.itemPrice = 75.0; cart14.couponCode = "PACK6"; cart14.order = order14;
        cart14.getCartDetails(); System.out.println("----------------");

        Order order15 = new Order();
        order15.orderId = 5015; order15.orderDate = "2026-03-15"; order15.deliveryStatus = "Processing"; order15.taxAmount = 200.0; order15.isGiftWrapped = false;
        Cart cart15 = new Cart();
        cart15.itemId = 115; cart15.quantity = 1; cart15.itemPrice = 9000.0; cart15.couponCode = "VIP"; cart15.order = order15;
        cart15.getCartDetails(); System.out.println("----------------");

        Order order16 = new Order();
        order16.orderId = 5016; order16.orderDate = "2026-03-16"; order16.deliveryStatus = "Shipped"; order16.taxAmount = 33.0; order16.isGiftWrapped = true;
        Cart cart16 = new Cart();
        cart16.itemId = 116; cart16.quantity = 4; cart16.itemPrice = 300.0; cart16.couponCode = "SALE"; cart16.order = order16;
        cart16.getCartDetails(); System.out.println("----------------");

        Order order17 = new Order();
        order17.orderId = 5017; order17.orderDate = "2026-03-17"; order17.deliveryStatus = "Pending"; order17.taxAmount = 14.2; order17.isGiftWrapped = false;
        Cart cart17 = new Cart();
        cart17.itemId = 117; cart17.quantity = 1; cart17.itemPrice = 450.0; cart17.couponCode = "MID"; cart17.order = order17;
        cart17.getCartDetails(); System.out.println("----------------");

        Order order18 = new Order();
        order18.orderId = 5018; order18.orderDate = "2026-03-18"; order18.deliveryStatus = "Delivered"; order18.taxAmount = 75.0; order18.isGiftWrapped = true;
        Cart cart18 = new Cart();
        cart18.itemId = 118; cart18.quantity = 2; cart18.itemPrice = 1500.0; cart18.couponCode = "DOUBLE"; cart18.order = order18;
        cart18.getCartDetails(); System.out.println("----------------");

        Order order19 = new Order();
        order19.orderId = 5019; order19.orderDate = "2026-03-19"; order19.deliveryStatus = "Processing"; order19.taxAmount = 5.5; order19.isGiftWrapped = false;
        Cart cart19 = new Cart();
        cart19.itemId = 119; cart19.quantity = 1; cart19.itemPrice = 120.0; cart19.couponCode = "LOW"; cart19.order = order19;
        cart19.getCartDetails(); System.out.println("----------------");

        Order order20 = new Order();
        order20.orderId = 5020; order20.orderDate = "2026-03-20"; order20.deliveryStatus = "Shipped"; order20.taxAmount = 300.0; order20.isGiftWrapped = true;
        Cart cart20 = new Cart();
        cart20.itemId = 120; cart20.quantity = 10; cart20.itemPrice = 1000.0; cart20.couponCode = "MAX"; cart20.order = order20;
        cart20.getCartDetails(); System.out.println("----------------");
    }
}