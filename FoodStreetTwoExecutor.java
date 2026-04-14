class FoodStreetTwoExecutor {
    public static void main(String[] args) {

        FoodStreet street = new FoodStreet();
        street.streetId = 2;
        street.streetName = "Indiranagar Street Food";
        street.location = "Bengaluru";

        Stall stall = new Stall();
        stall.stallId = 102;
        stall.stallName = "Chaat House";
        stall.speciality = "Pani Puri";

        boolean created = street.createStall(stall);
        System.out.println(created);

        street.getFoodStreetDetails();
    }
}