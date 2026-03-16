class WaterPump {

    static boolean isOn = false;
    static int maxSpeed = 10;
    static int currentSpeed = 2;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Water Pump is ON");
        else
            System.out.println("Water Pump is OFF");
    }

    static void increaseSpeed() {

        if (!isOn) {
            System.out.println("Pump is OFF. Cannot increase speed");
            return;
        }

        if (currentSpeed < maxSpeed) {
            currentSpeed++;
            System.out.println("Pump speed increased to " + currentSpeed);
        }
    }

    static void decreaseSpeed() {

        if (!isOn) {
            System.out.println("Pump is OFF. Cannot decrease speed");
            return;
        }

        if (currentSpeed > 0) {
            currentSpeed--;
            System.out.println("Pump speed decreased to " + currentSpeed);
        }
    }
}

class WaterPumpExecutor {
    public static void main(String[] args) {

        WaterPump.onOrOff(false);
        WaterPump.increaseSpeed();

        WaterPump.onOrOff(true);
        WaterPump.increaseSpeed();
        WaterPump.decreaseSpeed();
    }
}