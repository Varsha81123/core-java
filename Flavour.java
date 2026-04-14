class Flavour {

    int flavourId;
    String name;
    String type;

    public void getFlavourDetails() {
        System.out.println("getFlavourDetails invoked");
        System.out.println("the flavour id is: " + flavourId);
        System.out.println("the flavour name is: " + name);
        System.out.println("the flavour type is: " + type);
        System.out.println("getFlavourDetails ended");
    }
}