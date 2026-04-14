class FanThreeExecutor {
    public static void main(String[] args) {

        Capacitor capacitor = new Capacitor();

        capacitor.capacitorId = 203;
        capacitor.type = "Film";
        capacitor.voltage = 240.0;

        Fan fan = new Fan(103, "Orient", 4, capacitor);

        fan.getFanDetails();
    }
}