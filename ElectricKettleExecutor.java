class ElectricKettle {

    static boolean isOn = false;
    static int maxTemperature = 100;
    static int currentTemperature = 60;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Electric Kettle is ON");
        else
            System.out.println("Electric Kettle is OFF");
    }

    static void increaseTemperature() {

        if (!isOn) {
            System.out.println("Kettle is OFF. Cannot increase temperature");
            return;
        }

        if (currentTemperature < maxTemperature) {
            currentTemperature++;
            System.out.println("Temperature increased to " + currentTemperature);
        }
    }

    static void decreaseTemperature() {

        if (!isOn) {
            System.out.println("Kettle is OFF. Cannot decrease temperature");
            return;
        }

        if (currentTemperature > 0) {
            currentTemperature--;
            System.out.println("Temperature decreased to " + currentTemperature);
        }
    }
}

class ElectricKettleExecutor {
    public static void main(String[] args) {

        ElectricKettle.onOrOff(false);
        ElectricKettle.increaseTemperature();

        ElectricKettle.onOrOff(true);
        ElectricKettle.increaseTemperature();
        ElectricKettle.decreaseTemperature();
    }
}