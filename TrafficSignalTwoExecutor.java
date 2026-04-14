class TrafficSignalTwoExecutor {
    public static void main(String[] args) {

        TrafficSignal signal = new TrafficSignal();
        signal.signalId = 2;
        signal.location = "Silk Board";
        signal.signalType = "Manual";

        Cop cop = new Cop();
        cop.copId = 102;
        cop.name = "Suresh";
        cop.rank = "Sub-Inspector";

        boolean created = signal.createCop(cop);
        System.out.println(created);

        signal.getTrafficSignalDetails();
    }
}