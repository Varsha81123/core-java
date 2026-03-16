class Speaker {

    static boolean isOn = false;
    static int maxVolume = 10;
    static int currentVolume = 3;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Speaker is ON");
        else
            System.out.println("Speaker is OFF");
    }

    static void increaseVolume() {

        if (!isOn) {
            System.out.println("Speaker is OFF. Cannot increase volume");
            return;
        }

        if (currentVolume < maxVolume) {
            currentVolume++;
            System.out.println("Speaker Volume increased to " + currentVolume);
        }
    }

    static void decreaseVolume() {

        if (!isOn) {
            System.out.println("Speaker is OFF. Cannot decrease volume");
            return;
        }

        if (currentVolume > 0) {
            currentVolume--;
            System.out.println("Speaker Volume decreased to " + currentVolume);
        }
    }
}

class SpeakerExecutor {
    public static void main(String[] args) {

        Speaker.onOrOff(false);
        Speaker.increaseVolume();

        Speaker.onOrOff(true);
        Speaker.increaseVolume();
        Speaker.decreaseVolume();
    }
}