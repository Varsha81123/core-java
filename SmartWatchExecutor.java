class SmartWatch {

    static boolean isOn = false;
    static int maxBrightness = 10;
    static int currentBrightness = 4;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Smart Watch is ON");
        else
            System.out.println("Smart Watch is OFF");
    }

    static void increaseBrightness() {

        if (!isOn) {
            System.out.println("Watch is OFF. Cannot increase brightness");
            return;
        }

        if (currentBrightness < maxBrightness) {
            currentBrightness++;
            System.out.println("Brightness increased to " + currentBrightness);
        }
    }

    static void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Watch is OFF. Cannot decrease brightness");
            return;
        }

        if (currentBrightness > 0) {
            currentBrightness--;
            System.out.println("Brightness decreased to " + currentBrightness);
        }
    }
}

class SmartWatchExecutor {
    public static void main(String[] args) {

        SmartWatch.onOrOff(false);
        SmartWatch.increaseBrightness();

        SmartWatch.onOrOff(true);
        SmartWatch.increaseBrightness();
        SmartWatch.decreaseBrightness();
    }
}