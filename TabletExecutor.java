class Tablet {

    static boolean isOn = false;
    static int maxBrightness = 10;
    static int currentBrightness = 2;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Tablet is ON");
        else
            System.out.println("Tablet is OFF");
    }

    static void increaseBrightness() {

        if (!isOn) {
            System.out.println("Tablet is OFF. Cannot increase brightness");
            return;
        }

        if (currentBrightness < maxBrightness) {
            currentBrightness++;
            System.out.println("Brightness increased to " + currentBrightness);
        }
    }

    static void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Tablet is OFF. Cannot decrease brightness");
            return;
        }

        if (currentBrightness > 0) {
            currentBrightness--;
            System.out.println("Brightness decreased to " + currentBrightness);
        }
    }
}

class TabletExecutor {
    public static void main(String[] args) {

        Tablet.onOrOff(false);
        Tablet.increaseBrightness();

        Tablet.onOrOff(true);
        Tablet.increaseBrightness();
        Tablet.decreaseBrightness();
    }
}