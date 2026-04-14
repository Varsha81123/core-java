class PrisonOneExecutor {
    public static void main(String[] args) {

        Prison prison = new Prison();
        prison.prisonId = 1;
        prison.prisonName = "Central Jail";
        prison.location = "Bengaluru";

        Criminal criminal = new Criminal();
        criminal.criminalId = 101;
        criminal.name = "Ramesh";
        criminal.crimeType = "Robbery";

        prison.criminal = criminal;

        prison.getPrisonDetails();
    }
}