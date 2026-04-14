class Voter {

    int voterId;
    String voterName;
    String constituency;

    public void getVoterDetails() {
        System.out.println("getVoterDetails invoked");
        System.out.println("the voter id is: " + voterId);
        System.out.println("the voter name is: " + voterName);
        System.out.println("the constituency is: " + constituency);
        System.out.println("getVoterDetails ended");
    }
}