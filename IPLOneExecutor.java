class IPLOneExecutor {
    public static void main(String[] args) {

        IPL ipl = new IPL();
        ipl.iplId = 1;
        ipl.season = "IPL 2026";
        ipl.totalTeams = 10;

        RCB rcb = new RCB();
        rcb.teamId = 101;
        rcb.captain = "Faf du Plessis";
        rcb.homeGround = "Chinnaswamy Stadium";

        ipl.rcb = rcb;

        ipl.getIPLDetails();
    }
}