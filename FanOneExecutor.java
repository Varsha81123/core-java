class FanOneExecutor {
    public static void main(String[] args) {

        Fan fan = new Fan();
        fan.fanId = 101;
        fan.brand = "Usha";
        fan.speed = 3;

        Capacitor capacitor = new Capacitor();
        capacitor.capacitorId = 201;
        capacitor.type = "Electrolytic";
        capacitor.voltage = 220.5;

        fan.capacitor = capacitor;

        fan.getFanDetails();
    }
}