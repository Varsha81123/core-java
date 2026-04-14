class FreeBusTravelTwoExecutor {
    public static void main(String[] args) {

        FreeBusTravel travel = new FreeBusTravel();
        travel.travelId = 2;
        travel.passengerName = "Meena";
        travel.schemeName = "Shakti Scheme";

        Aadhar aadhar = new Aadhar();
        aadhar.aadharNumber = 987654321012L;
        aadhar.holderName = "Meena";
        aadhar.address = "Mysuru";

        boolean created = travel.createAadhar(aadhar);
        System.out.println(created);

        travel.getTravelDetails();
    }
}