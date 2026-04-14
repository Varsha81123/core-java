
class TrafficSignalOneExecutor {
    public static void main(String[] args) {

        TrafficSignal signal = new TrafficSignal();
        signal.signalId = 1;
        signal.location = "MG Road";
        signal.signalType = "Automatic";

        Cop cop = new Cop();
        cop.copId = 101;
        cop.name = "Ravi";
        cop.rank = "Inspector";

        signal.cop = cop;

        signal.getTrafficSignalDetails();
    }
}