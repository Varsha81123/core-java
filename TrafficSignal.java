class TrafficSignal {

    int signalId;
    String location;
    String signalType;
    Cop cop;

    public void getTrafficSignalDetails() {
        System.out.println("getTrafficSignalDetails invoked");
        System.out.println("the signal id is: " + signalId);
        System.out.println("the signal location is: " + location);
        System.out.println("the signal type is: " + signalType);
        cop.getCopDetails();
        System.out.println("getTrafficSignalDetails ended");
    }

    TrafficSignal(int signalId, String location, String signalType, Cop cop) {
        this.signalId = signalId;
        this.location = location;
        this.signalType = signalType;
        this.cop = cop;
    }

    TrafficSignal() {

    }

    public boolean createCop(Cop cop) {
        this.cop = cop;
        return true;
    }
}