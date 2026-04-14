class PrisonThreeExecutor {
    public static void main(String[] args) {

        Criminal criminal = new Criminal();
        criminal.criminalId = 103;
        criminal.name = "Mahesh";
        criminal.crimeType = "Cyber Crime";

        Prison prison = new Prison(3, "High Security Jail", "Chennai", criminal);

        prison.getPrisonDetails();
    }
}