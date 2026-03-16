class Refrigerator {

    static boolean isOn = false;
    static int maxTemp = 10;
    static int currentTemp = 5;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Refrigerator is ON");
        else
            System.out.println("Refrigerator is OFF");
    }

    static void increaseTemperature() {

        if (!isOn) {
            System.out.println("Refrigerator is OFF. Cannot increase temperature");
            return;
        }

        if (currentTemp < maxTemp) {
            currentTemp++;
            System.out.println("Temperature increased to " + currentTemp);
        }
    }

    static void decreaseTemperature() {

        if (!isOn) {
            System.out.println("Refrigerator is OFF. Cannot decrease temperature");
            return;
        }

        if (currentTemp > 0) {
            currentTemp--;
            System.out.println("Temperature decreased to " + currentTemp);
        }
    }
}

class RefrigeratorExecutor {
    public static void main(String[] args) {

        Refrigerator.onOrOff(false);
        Refrigerator.increaseTemperature();

        Refrigerator.onOrOff(true);
        Refrigerator.increaseTemperature();
        Refrigerator.decreaseTemperature();
    }
}