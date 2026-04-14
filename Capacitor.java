class Capacitor {

    int capacitorId;
    String type;
    double voltage;

    public void getCapacitorDetails() {
        System.out.println("getCapacitorDetails invoked");
        System.out.println("the capacitor id is: " + capacitorId);
        System.out.println("the capacitor type is: " + type);
        System.out.println("the capacitor voltage is: " + voltage);
        System.out.println("getCapacitorDetails ended");
    }
}