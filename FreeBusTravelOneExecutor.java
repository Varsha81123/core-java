class FreeBusTravelOneExecutor {
    public static void main(String[] args) {

        FreeBusTravel travel = new FreeBusTravel();
        travel.travelId = 1;
        travel.passengerName = "Anjali";
        travel.schemeName = "Shakti Scheme";

        Aadhar aadhar = new Aadhar();
        aadhar.aadharNumber = 123456789012L;
        aadhar.holderName = "Anjali";
        aadhar.address = "Bengaluru";

        travel.aadhar = aadhar;

        travel.getTravelDetails();
    }
}