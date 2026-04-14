class PoliticianThreeExecutor {
    public static void main(String[] args) {

        Voter voter = new Voter();
        voter.voterId = 103;
        voter.voterName = "Anjali";
        voter.constituency = "Hubli";

        Politician politician = new Politician(3, "Mahesh", "PQR Party", voter);

        politician.getPoliticianDetails();
    }
}