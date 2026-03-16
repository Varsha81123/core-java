class Mobile {

    static boolean isOn = false;
    static int maxBrightness = 10;
    static int currentBrightness = 4;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Mobile is ON");
        else
            System.out.println("Mobile is OFF");
    }

    static void increaseBrightness() {

        if (!isOn) {
            System.out.println("Mobile is OFF. Cannot increase brightness");
            return;
        }

        if (currentBrightness < maxBrightness) {
            currentBrightness++;
            System.out.println("Brightness increased to " + currentBrightness);
        }
    }

    static void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Mobile is OFF. Cannot decrease brightness");
            return;
        }

        if (currentBrightness > 0) {
            currentBrightness--;
            System.out.println("Brightness decreased to " + currentBrightness);
        }
    }
}

class MobileExecutor {
    public static void main(String[] args) {

        Mobile.onOrOff(false);
        Mobile.increaseBrightness();

        Mobile.onOrOff(true);
        Mobile.increaseBrightness();
        Mobile.decreaseBrightness();
    }
}