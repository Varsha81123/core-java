class FoodStreetThreeExecutor {
    public static void main(String[] args) {

        Stall stall = new Stall();
        stall.stallId = 103;
        stall.stallName = "Juice Point";
        stall.speciality = "Fresh Mango Juice";

        FoodStreet street = new FoodStreet(3, "Jayanagar Food Street", "Bengaluru", stall);

        street.getFoodStreetDetails();
    }
}