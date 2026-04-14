class IPL {

    int iplId;
    String season;
    int totalTeams;
    RCB rcb;

    public void getIPLDetails() {
        System.out.println("getIPLDetails invoked");
        System.out.println("the ipl id is: " + iplId);
        System.out.println("the season is: " + season);
        System.out.println("the total teams are: " + totalTeams);
        rcb.getRCBDetails();
        System.out.println("getIPLDetails ended");
    }

    IPL(int iplId, String season, int totalTeams, RCB rcb) {
        this.iplId = iplId;
        this.season = season;
        this.totalTeams = totalTeams;
        this.rcb = rcb;
    }

    IPL() {

    }

    public boolean createRCB(RCB rcb) {
        this.rcb = rcb;
        return true;
    }
}