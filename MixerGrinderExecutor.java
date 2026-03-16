class MixerGrinder {

    static boolean isOn = false;
    static int maxSpeed = 10;
    static int currentSpeed = 3;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Mixer Grinder is ON");
        else
            System.out.println("Mixer Grinder is OFF");
    }

    static void increaseSpeed() {

        if (!isOn) {
            System.out.println("Mixer is OFF. Cannot increase speed");
            return;
        }

        if (currentSpeed < maxSpeed) {
            currentSpeed++;
            System.out.println("Speed increased to " + currentSpeed);
        }
    }

    static void decreaseSpeed() {

        if (!isOn) {
            System.out.println("Mixer is OFF. Cannot decrease speed");
            return;
        }

        if (currentSpeed > 0) {
            currentSpeed--;
            System.out.println("Speed decreased to " + currentSpeed);
        }
    }
}

class MixerGrinderExecutor {
    public static void main(String[] args) {

        MixerGrinder.onOrOff(false);
        MixerGrinder.increaseSpeed();

        MixerGrinder.onOrOff(true);
        MixerGrinder.increaseSpeed();
        MixerGrinder.decreaseSpeed();
    }
}