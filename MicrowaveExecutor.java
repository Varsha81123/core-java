class Microwave {

    static boolean isOn = false;
    static int maxPower = 10;
    static int currentPower = 4;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Microwave is ON");
        else
            System.out.println("Microwave is OFF");
    }

    static void increasePower() {

        if (!isOn) {
            System.out.println("Microwave is OFF. Cannot increase power");
            return;
        }

        if (currentPower < maxPower) {
            currentPower++;
            System.out.println("Power increased to " + currentPower);
        }
    }

    static void decreasePower() {

        if (!isOn) {
            System.out.println("Microwave is OFF. Cannot decrease power");
            return;
        }

        if (currentPower > 0) {
            currentPower--;
            System.out.println("Power decreased to " + currentPower);
        }
    }
}

class MicrowaveExecutor {
    public static void main(String[] args) {

        Microwave.onOrOff(false);
        Microwave.increasePower();

        Microwave.onOrOff(true);
        Microwave.increasePower();
        Microwave.decreasePower();
    }
}