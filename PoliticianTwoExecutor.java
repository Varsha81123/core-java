class PoliticianTwoExecutor {
    public static void main(String[] args) {

        Politician politician = new Politician();
        politician.politicianId = 2;
        politician.name = "Suresh";
        politician.party = "XYZ Party";

        Voter voter = new Voter();
        voter.voterId = 102;
        voter.voterName = "Rahul";
        voter.constituency = "Mysuru";

        boolean created = politician.createVoter(voter);
        System.out.println(created);

        politician.getPoliticianDetails();
    }
}