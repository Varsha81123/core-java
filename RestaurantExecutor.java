class RestaurantExecutor {
    public static void main(String[] args) {
        Chef c1 = new Chef();
        c1.chefId = 601; c1.chefName = "Gordon"; c1.specialty = "Beef Wellington"; c1.yearsOfExperience = 25; c1.hasMichelinStar = true;
        Restaurant r1 = new Restaurant();
        r1.restaurantName = "Hell's Kitchen"; r1.cuisineType = "British"; r1.averageRating = 4.8; r1.seatingCapacity = 150; r1.headChef = c1;
        r1.getRestaurantDetails(); System.out.println("----------------");

        Chef c2 = new Chef();
        c2.chefId = 602; c2.chefName = "Vikas"; c2.specialty = "Tandoori Chicken"; c2.yearsOfExperience = 20; c2.hasMichelinStar = true;
        Restaurant r2 = new Restaurant();
        r2.restaurantName = "Junoon"; r2.cuisineType = "Indian"; r2.averageRating = 4.7; r2.seatingCapacity = 100; r2.headChef = c2;
        r2.getRestaurantDetails(); System.out.println("----------------");

        Chef c3 = new Chef();
        c3.chefId = 603; c3.chefName = "Massimo"; c3.specialty = "Lasagna"; c3.yearsOfExperience = 30; c3.hasMichelinStar = true;
        Restaurant r3 = new Restaurant();
        r3.restaurantName = "Osteria"; r3.cuisineType = "Italian"; r3.averageRating = 4.9; r3.seatingCapacity = 40; r3.headChef = c3;
        r3.getRestaurantDetails(); System.out.println("----------------");

        Chef c4 = new Chef();
        c4.chefId = 604; c4.chefName = "Jiro"; c4.specialty = "Sushi"; c4.yearsOfExperience = 50; c4.hasMichelinStar = true;
        Restaurant r4 = new Restaurant();
        r4.restaurantName = "Sukiyabashi"; r4.cuisineType = "Japanese"; r4.averageRating = 5.0; r4.seatingCapacity = 10; r4.headChef = c4;
        r4.getRestaurantDetails(); System.out.println("----------------");

        Chef c5 = new Chef();
        c5.chefId = 605; c5.chefName = "Marco"; c5.specialty = "Risotto"; c5.yearsOfExperience = 35; c5.hasMichelinStar = true;
        Restaurant r5 = new Restaurant();
        r5.restaurantName = "White Star"; r5.cuisineType = "French"; r5.averageRating = 4.6; r5.seatingCapacity = 80; r5.headChef = c5;
        r5.getRestaurantDetails(); System.out.println("----------------");

        Chef c6 = new Chef();
        c6.chefId = 606; c6.chefName = "Ranveer"; c6.specialty = "Lucknowi Kebab"; c6.yearsOfExperience = 15; c6.hasMichelinStar = false;
        Restaurant r6 = new Restaurant();
        r6.restaurantName = "Tadka Hub"; r6.cuisineType = "Mughlai"; r6.averageRating = 4.5; r6.seatingCapacity = 120; r6.headChef = c6;
        r6.getRestaurantDetails(); System.out.println("----------------");

        Chef c7 = new Chef();
        c7.chefId = 607; c7.chefName = "Wolfgang"; c7.specialty = "Smoked Salmon Pizza"; c7.yearsOfExperience = 40; c7.hasMichelinStar = true;
        Restaurant r7 = new Restaurant();
        r7.restaurantName = "Spago"; r7.cuisineType = "Californian"; r7.averageRating = 4.7; r7.seatingCapacity = 200; r7.headChef = c7;
        r7.getRestaurantDetails(); System.out.println("----------------");

        Chef c8 = new Chef();
        c8.chefId = 608; c8.chefName = "Sanjeev"; c8.specialty = "Shaam Savera"; c8.yearsOfExperience = 32; c8.hasMichelinStar = false;
        Restaurant r8 = new Restaurant();
        r8.restaurantName = "Yellow Chilli"; r8.cuisineType = "North Indian"; r8.averageRating = 4.4; r8.seatingCapacity = 90; r8.headChef = c8;
        r8.getRestaurantDetails(); System.out.println("----------------");

        Chef c9 = new Chef();
        c9.chefId = 609; c9.chefName = "René"; c9.specialty = "Fermented Vegetables"; c9.yearsOfExperience = 22; c9.hasMichelinStar = true;
        Restaurant r9 = new Restaurant();
        r9.restaurantName = "Noma"; r9.cuisineType = "Nordic"; r9.averageRating = 4.9; r9.seatingCapacity = 45; r9.headChef = c9;
        r9.getRestaurantDetails(); System.out.println("----------------");

        Chef c10 = new Chef();
        c10.chefId = 610; c10.chefName = "Heston"; c10.specialty = "Meat Fruit"; c10.yearsOfExperience = 28; c10.hasMichelinStar = true;
        Restaurant r10 = new Restaurant();
        r10.restaurantName = "Fat Duck"; r10.cuisineType = "Molecular"; r10.averageRating = 4.8; r10.seatingCapacity = 50; r10.headChef = c10;
        r10.getRestaurantDetails(); System.out.println("----------------");

        Chef c11 = new Chef();
        c11.chefId = 611; c11.chefName = "Jamie"; c11.specialty = "Pasta Carbonara"; c11.yearsOfExperience = 24; c11.hasMichelinStar = false;
        Restaurant r11 = new Restaurant();
        r11.restaurantName = "Jamie's Italian"; r11.cuisineType = "Italian-Casual"; r11.averageRating = 4.1; r11.seatingCapacity = 180; r11.headChef = c11;
        r11.getRestaurantDetails(); System.out.println("----------------");

        Chef c12 = new Chef();
        c12.chefId = 612; c12.chefName = "Pujol"; c12.specialty = "Mole Madre"; c12.yearsOfExperience = 18; c12.hasMichelinStar = true;
        Restaurant r12 = new Restaurant();
        r12.restaurantName = "Enrique's"; r12.cuisineType = "Mexican"; r12.averageRating = 4.7; r12.seatingCapacity = 60; r12.headChef = c12;
        r12.getRestaurantDetails(); System.out.println("----------------");

        Chef c13 = new Chef();
        c13.chefId = 613; c13.chefName = "Thomas"; c13.specialty = "Oysters and Pearls"; c13.yearsOfExperience = 38; c13.hasMichelinStar = true;
        Restaurant r13 = new Restaurant();
        r13.restaurantName = "French Laundry"; r13.cuisineType = "American-French"; r13.averageRating = 4.9; r13.seatingCapacity = 65; r13.headChef = c13;
        r13.getRestaurantDetails(); System.out.println("----------------");

        Chef c14 = new Chef();
        c14.chefId = 614; c14.chefName = "Nigella"; c14.specialty = "Chocolate Cake"; c14.yearsOfExperience = 21; c14.hasMichelinStar = false;
        Restaurant r14 = new Restaurant();
        r14.restaurantName = "Home Kitchen"; r14.cuisineType = "Comfort"; r14.averageRating = 4.3; r14.seatingCapacity = 30; r14.headChef = c14;
        r14.getRestaurantDetails(); System.out.println("----------------");

        Chef c15 = new Chef();
        c15.chefId = 615; c15.chefName = "Alain"; c15.specialty = "Duck Confit"; c15.yearsOfExperience = 45; c15.hasMichelinStar = true;
        Restaurant r15 = new Restaurant();
        r15.restaurantName = "Le Louis XV"; r15.cuisineType = "French-Riviera"; r15.averageRating = 4.9; r15.seatingCapacity = 55; r15.headChef = c15;
        r15.getRestaurantDetails(); System.out.println("----------------");

        Chef c16 = new Chef();
        c16.chefId = 616; c16.chefName = "Kunal"; c16.specialty = "Paneer Tikka"; c16.yearsOfExperience = 12; c16.hasMichelinStar = false;
        Restaurant r16 = new Restaurant();
        r16.restaurantName = "Patiala Shahi"; r16.cuisineType = "Punjabi"; r16.averageRating = 4.2; r16.seatingCapacity = 110; r16.headChef = c16;
        r16.getRestaurantDetails(); System.out.println("----------------");

        Chef c17 = new Chef();
        c17.chefId = 617; c17.chefName = "Yoshihiro"; c17.specialty = "Kaiseki"; c17.yearsOfExperience = 27; c17.hasMichelinStar = true;
        Restaurant r17 = new Restaurant();
        r17.restaurantName = "Kikunoi"; r17.cuisineType = "Kyoto-style"; r17.averageRating = 4.8; r17.seatingCapacity = 25; r17.headChef = c17;
        r17.getRestaurantDetails(); System.out.println("----------------");

        Chef c18 = new Chef();
        c18.chefId = 618; c18.chefName = "Zahra"; c18.specialty = "Hummus Platters"; c18.yearsOfExperience = 10; c18.hasMichelinStar = false;
        Restaurant r18 = new Restaurant();
        r18.restaurantName = "Petra Eat"; r18.cuisineType = "Middle Eastern"; r18.averageRating = 4.0; r18.seatingCapacity = 75; r18.headChef = c18;
        r18.getRestaurantDetails(); System.out.println("----------------");

        Chef c19 = new Chef();
        c19.chefId = 619; c19.chefName = "Elena"; c19.specialty = "Arzak Egg"; c19.yearsOfExperience = 19; c19.hasMichelinStar = true;
        Restaurant r19 = new Restaurant();
        r19.restaurantName = "Arzak"; r19.cuisineType = "Basque"; r19.averageRating = 4.8; r19.seatingCapacity = 40; r19.headChef = c19;
        r19.getRestaurantDetails(); System.out.println("----------------");

        Chef c20 = new Chef();
        c20.chefId = 620; c20.chefName = "Andre"; c20.specialty = "Octaphilosophy"; c20.yearsOfExperience = 23; c20.hasMichelinStar = true;
        Restaurant r20 = new Restaurant();
        r20.restaurantName = "Restaurant Andre"; r20.cuisineType = "Fusion"; r20.averageRating = 4.7; r20.seatingCapacity = 30; r20.headChef = c20;
        r20.getRestaurantDetails(); System.out.println("----------------");

        Chef c21 = new Chef();
        c21.chefId = 621; c21.chefName = "Gaggan"; c21.specialty = "Lick it Up"; c21.yearsOfExperience = 17; c21.hasMichelinStar = true;
        Restaurant r21 = new Restaurant();
        r21.restaurantName = "Gaggan Anand"; r21.cuisineType = "Progressive Indian"; r21.averageRating = 4.9; r21.seatingCapacity = 20; r21.headChef = c21;
        r21.getRestaurantDetails(); System.out.println("----------------");

        Chef c22 = new Chef();
        c22.chefId = 622; c22.chefName = "Bobby"; c22.specialty = "Grilled Salmon"; c22.yearsOfExperience = 26; c22.hasMichelinStar = false;
        Restaurant r22 = new Restaurant();
        r22.restaurantName = "Mesa Grill"; r22.cuisineType = "Southwestern"; r22.averageRating = 4.3; r22.seatingCapacity = 140; r22.headChef = c22;
        r22.getRestaurantDetails(); System.out.println("----------------");

        Chef c23 = new Chef();
        c23.chefId = 623; c23.chefName = "Niki"; c23.specialty = "Kaiseki-Niki"; c23.yearsOfExperience = 14; c23.hasMichelinStar = true;
        Restaurant r23 = new Restaurant();
        r23.restaurantName = "n/naka"; r23.cuisineType = "Japanese-Modern"; r23.averageRating = 4.8; r23.seatingCapacity = 26; r23.headChef = c23;
        r23.getRestaurantDetails(); System.out.println("----------------");

        Chef c24 = new Chef();
        c24.chefId = 624; c24.chefName = "Seiji"; c24.specialty = "Ayu Fish"; c24.yearsOfExperience = 33; c24.hasMichelinStar = true;
        Restaurant r24 = new Restaurant();
        r24.restaurantName = "Ryugin"; r24.cuisineType = "Japanese-Trad"; r24.averageRating = 4.9; r24.seatingCapacity = 18; r24.headChef = c24;
        r24.getRestaurantDetails(); System.out.println("----------------");

        Chef c25 = new Chef();
        c25.chefId = 625; c25.chefName = "Garima"; c25.specialty = "Corn-based"; c25.yearsOfExperience = 11; c25.hasMichelinStar = true;
        Restaurant r25 = new Restaurant();
        r25.restaurantName = "Gaa"; r25.cuisineType = "Modern Thai"; r25.averageRating = 4.6; r25.seatingCapacity = 35; r25.headChef = c25;
        r25.getRestaurantDetails(); System.out.println("----------------");

        Chef c26 = new Chef();
        c26.chefId = 626; c26.chefName = "Dominique"; c26.specialty = "Cronut"; c26.yearsOfExperience = 16; c26.hasMichelinStar = false;
        Restaurant r26 = new Restaurant();
        r26.restaurantName = "Ansel Bakery"; r26.cuisineType = "Bakery"; r26.averageRating = 4.5; r26.seatingCapacity = 15; r26.headChef = c26;
        r26.getRestaurantDetails(); System.out.println("----------------");

        Chef c27 = new Chef();
        c27.chefId = 627; c27.chefName = "Virgilio"; c27.specialty = "Altitude Dishesh"; c27.yearsOfExperience = 21; c27.hasMichelinStar = true;
        Restaurant r27 = new Restaurant();
        r27.restaurantName = "Central"; r27.cuisineType = "Peruvian"; r27.averageRating = 4.9; r27.seatingCapacity = 40; r27.headChef = c27;
        r27.getRestaurantDetails(); System.out.println("----------------");

        Chef c28 = new Chef();
        c28.chefId = 628; c28.chefName = "Ana"; c28.specialty = "Slovenian Stew"; c28.yearsOfExperience = 24; c28.hasMichelinStar = true;
        Restaurant r28 = new Restaurant();
        r28.restaurantName = "Hiša Franko"; r28.cuisineType = "Slovenian"; r28.averageRating = 4.7; r28.seatingCapacity = 38; r28.headChef = c28;
        r28.getRestaurantDetails(); System.out.println("----------------");

        Chef c29 = new Chef();
        c29.chefId = 629; c29.chefName = "Daniel"; c29.specialty = "Duck Apicius"; c29.yearsOfExperience = 31; c29.hasMichelinStar = true;
        Restaurant r29 = new Restaurant();
        r29.restaurantName = "Eleven Madison"; r29.cuisineType = "Vegan-Modern"; r29.averageRating = 4.9; r29.seatingCapacity = 80; r29.headChef = c29;
        r29.getRestaurantDetails(); System.out.println("----------------");
    }
}