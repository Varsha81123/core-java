class PrisonTwoExecutor {
    public static void main(String[] args) {

        Prison prison = new Prison();
        prison.prisonId = 2;
        prison.prisonName = "District Jail";
        prison.location = "Mysuru";

        Criminal criminal = new Criminal();
        criminal.criminalId = 102;
        criminal.name = "Suresh";
        criminal.crimeType = "Fraud";

        boolean created = prison.createCriminal(criminal);
        System.out.println(created);

        prison.getPrisonDetails();
    }
}