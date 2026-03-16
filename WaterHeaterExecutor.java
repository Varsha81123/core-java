class WaterHeater {

    static boolean isOn = false;
    static int maxTemperature = 90;
    static int currentTemperature = 50;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Water Heater is ON");
        else
            System.out.println("Water Heater is OFF");
    }

    static void increaseTemperature() {

        if (!isOn) {
            System.out.println("Heater is OFF. Cannot increase temperature");
            return;
        }

        if (currentTemperature < maxTemperature) {
            currentTemperature++;
            System.out.println("Temperature increased to " + currentTemperature);
        }
    }

    static void decreaseTemperature() {

        if (!isOn) {
            System.out.println("Heater is OFF. Cannot decrease temperature");
            return;
        }

        if (currentTemperature > 0) {
            currentTemperature--;
            System.out.println("Temperature decreased to " + currentTemperature);
        }
    }
}

class WaterHeaterExecutor {
    public static void main(String[] args) {

        WaterHeater.onOrOff(false);
        WaterHeater.increaseTemperature();

        WaterHeater.onOrOff(true);
        WaterHeater.increaseTemperature();
        WaterHeater.decreaseTemperature();
    }
}