class AirConditioner {

    static boolean isOn = false;
    static int maxTemp = 30;
    static int currentTemp = 24;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("AC is ON");
        else
            System.out.println("AC is OFF");
    }

    static void increaseTemperature() {

        if (!isOn) {
            System.out.println("AC is OFF. Cannot increase temperature");
            return;
        }

        if (currentTemp < maxTemp) {
            currentTemp++;
            System.out.println("Temperature increased to " + currentTemp);
        }
    }

    static void decreaseTemperature() {

        if (!isOn) {
            System.out.println("AC is OFF. Cannot decrease temperature");
            return;
        }

        if (currentTemp > 16) {
            currentTemp--;
            System.out.println("Temperature decreased to " + currentTemp);
        }
    }
}

class ACExecutor {
    public static void main(String[] args) {

        AirConditioner.onOrOff(false);
        AirConditioner.increaseTemperature();

        AirConditioner.onOrOff(true);
        AirConditioner.increaseTemperature();
        AirConditioner.decreaseTemperature();
    }
}