class PoliticianOneExecutor {
    public static void main(String[] args) {

        Politician politician = new Politician();
        politician.politicianId = 1;
        politician.name = "Ravi Kumar";
        politician.party = "ABC Party";

        Voter voter = new Voter();
        voter.voterId = 101;
        voter.voterName = "Sita";
        voter.constituency = "Bengaluru South";

        politician.voter = voter;

        politician.getPoliticianDetails();
    }
}