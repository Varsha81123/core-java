class TrafficSignalThreeExecutor {
    public static void main(String[] args) {

        Cop cop = new Cop();
        cop.copId = 103;
        cop.name = "Mahesh";
        cop.rank = "Constable";

        TrafficSignal signal = new TrafficSignal(3, "Whitefield", "Smart Signal", cop);

        signal.getTrafficSignalDetails();
    }
}