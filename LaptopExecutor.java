class Laptop {

    static boolean isOn = false;
    static int maxBrightness = 10;
    static int currentBrightness = 3;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Laptop is ON");
        else
            System.out.println("Laptop is OFF");
    }

    static void increaseBrightness() {

        if (!isOn) {
            System.out.println("Laptop is OFF. Cannot increase brightness");
            return;
        }

        if (currentBrightness < maxBrightness) {
            currentBrightness++;
            System.out.println("Brightness increased to " + currentBrightness);
        }
    }

    static void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Laptop is OFF. Cannot decrease brightness");
            return;
        }

        if (currentBrightness > 0) {
            currentBrightness--;
            System.out.println("Brightness decreased to " + currentBrightness);
        }
    }
}

class LaptopExecutor {
    public static void main(String[] args) {

        Laptop.onOrOff(false);
        Laptop.increaseBrightness();

        Laptop.onOrOff(true);
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.decreaseBrightness();
    }
}