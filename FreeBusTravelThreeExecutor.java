class FreeBusTravelThreeExecutor {
    public static void main(String[] args) {

        Aadhar aadhar = new Aadhar();
        aadhar.aadharNumber = 111122223333L;
        aadhar.holderName = "Lakshmi";
        aadhar.address = "Hubli";

        FreeBusTravel travel = new FreeBusTravel(3, "Lakshmi", "Shakti Scheme", aadhar);

        travel.getTravelDetails();
    }
}