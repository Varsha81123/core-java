class SmartLight {

    static boolean isOn = false;
    static int maxBrightness = 10;
    static int currentBrightness = 6;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Smart Light is ON");
        else
            System.out.println("Smart Light is OFF");
    }

    static void increaseBrightness() {

        if (!isOn) {
            System.out.println("Light is OFF. Cannot increase brightness");
            return;
        }

        if (currentBrightness < maxBrightness) {
            currentBrightness++;
            System.out.println("Brightness increased to " + currentBrightness);
        }
    }

    static void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Light is OFF. Cannot decrease brightness");
            return;
        }

        if (currentBrightness > 0) {
            currentBrightness--;
            System.out.println("Brightness decreased to " + currentBrightness);
        }
    }
}

class SmartLightExecutor {
    public static void main(String[] args) {

        SmartLight.onOrOff(false);
        SmartLight.increaseBrightness();

        SmartLight.onOrOff(true);
        SmartLight.increaseBrightness();
        SmartLight.decreaseBrightness();
    }
}