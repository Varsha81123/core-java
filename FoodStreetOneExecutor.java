class FoodStreetOneExecutor {
    public static void main(String[] args) {

        FoodStreet street = new FoodStreet();
        street.streetId = 1;
        street.streetName = "VV Puram Food Street";
        street.location = "Bengaluru";

        Stall stall = new Stall();
        stall.stallId = 101;
        stall.stallName = "Dosa Corner";
        stall.speciality = "Butter Dosa";

        street.stall = stall;

        street.getFoodStreetDetails();
    }
}