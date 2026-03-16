class Projector {

    static boolean isOn = false;
    static int maxBrightness = 10;
    static int currentBrightness = 5;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Projector is ON");
        else
            System.out.println("Projector is OFF");
    }

    static void increaseBrightness() {

        if (!isOn) {
            System.out.println("Projector is OFF. Cannot increase brightness");
            return;
        }

        if (currentBrightness < maxBrightness) {
            currentBrightness++;
            System.out.println("Brightness increased to " + currentBrightness);
        }
    }

    static void decreaseBrightness() {

        if (!isOn) {
            System.out.println("Projector is OFF. Cannot decrease brightness");
            return;
        }

        if (currentBrightness > 0) {
            currentBrightness--;
            System.out.println("Brightness decreased to " + currentBrightness);
        }
    }
}

class ProjectorExecutor {
    public static void main(String[] args) {

        Projector.onOrOff(false);
        Projector.increaseBrightness();

        Projector.onOrOff(true);
        Projector.increaseBrightness();
        Projector.decreaseBrightness();
    }
}