class IPLTwoExecutor {
    public static void main(String[] args) {

        IPL ipl = new IPL();
        ipl.iplId = 2;
        ipl.season = "IPL 2025";
        ipl.totalTeams = 10;

        RCB rcb = new RCB();
        rcb.teamId = 102;
        rcb.captain = "Virat Kohli";
        rcb.homeGround = "Chinnaswamy Stadium";

        boolean created = ipl.createRCB(rcb);
        System.out.println(created);

        ipl.getIPLDetails();
    }
}