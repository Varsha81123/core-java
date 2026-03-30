class Restaurant {
    String restaurantName;
    String cuisineType;
    double averageRating;
    int seatingCapacity;
    Chef headChef;

    public void getRestaurantDetails() {
        System.out.println("Restaurant: " + restaurantName);
        System.out.println("Cuisine: " + cuisineType);
        System.out.println("Rating: " + averageRating + " Stars");
        System.out.println("Capacity: " + seatingCapacity);
        headChef.getChefDetails();
    }
}