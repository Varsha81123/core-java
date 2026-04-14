class IPLThreeExecutor {
    public static void main(String[] args) {

        RCB rcb = new RCB();
        rcb.teamId = 103;
        rcb.captain = "Rajat Patidar";
        rcb.homeGround = "Chinnaswamy Stadium";

        IPL ipl = new IPL(3, "IPL 2024", 10, rcb);

        ipl.getIPLDetails();
    }
}