class Cop {

    int copId;
    String name;
    String rank;

    public void getCopDetails() {
        System.out.println("getCopDetails invoked");
        System.out.println("the cop id is: " + copId);
        System.out.println("the cop name is: " + name);
        System.out.println("the cop rank is: " + rank);
        System.out.println("getCopDetails ended");
    }
}