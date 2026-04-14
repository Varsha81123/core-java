class FreeBusTravel {

    int travelId;
    String passengerName;
    String schemeName;
    Aadhar aadhar;

    public void getTravelDetails() {
        System.out.println("getTravelDetails invoked");
        System.out.println("the travel id is: " + travelId);
        System.out.println("the passenger name is: " + passengerName);
        System.out.println("the scheme name is: " + schemeName);
        aadhar.getAadharDetails();
        System.out.println("getTravelDetails ended");
    }

    FreeBusTravel(int travelId, String passengerName, String schemeName, Aadhar aadhar) {
        this.travelId = travelId;
        this.passengerName = passengerName;
        this.schemeName = schemeName;
        this.aadhar = aadhar;
    }

    FreeBusTravel() {

    }

    public boolean createAadhar(Aadhar aadhar) {
        this.aadhar = aadhar;
        return true;
    }
}