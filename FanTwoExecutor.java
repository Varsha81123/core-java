class FanTwoExecutor {
    public static void main(String[] args) {

        Fan fan = new Fan();
        fan.fanId = 102;
        fan.brand = "Havells";
        fan.speed = 5;

        Capacitor capacitor = new Capacitor();
        capacitor.capacitorId = 202;
        capacitor.type = "Ceramic";
        capacitor.voltage = 230.0;

        boolean created = fan.createCapacitor(capacitor);
        System.out.println(created);

        fan.getFanDetails();
    }
}