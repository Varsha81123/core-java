class FoodStreet {

    int streetId;
    String streetName;
    String location;
    Stall stall;

    public void getFoodStreetDetails() {
        System.out.println("getFoodStreetDetails invoked");
        System.out.println("the street id is: " + streetId);
        System.out.println("the street name is: " + streetName);
        System.out.println("the street location is: " + location);
        stall.getStallDetails();
        System.out.println("getFoodStreetDetails ended");
    }

    FoodStreet(int streetId, String streetName, String location, Stall stall) {
        this.streetId = streetId;
        this.streetName = streetName;
        this.location = location;
        this.stall = stall;
    }

    FoodStreet() {

    }

    public boolean createStall(Stall stall) {
        this.stall = stall;
        return true;
    }
}