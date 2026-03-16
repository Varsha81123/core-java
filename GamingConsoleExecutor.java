class GamingConsole {

    static boolean isOn = false;
    static int maxVolume = 10;
    static int currentVolume = 3;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Gaming Console is ON");
        else
            System.out.println("Gaming Console is OFF");
    }

    static void increaseVolume() {

        if (!isOn) {
            System.out.println("Console is OFF. Cannot increase volume");
            return;
        }

        if (currentVolume < maxVolume) {
            currentVolume++;
            System.out.println("Volume increased to " + currentVolume);
        }
    }

    static void decreaseVolume() {

        if (!isOn) {
            System.out.println("Console is OFF. Cannot decrease volume");
            return;
        }

        if (currentVolume > 0) {
            currentVolume--;
            System.out.println("Volume decreased to " + currentVolume);
        }
    }
}

class GamingConsoleExecutor {
    public static void main(String[] args) {

        GamingConsole.onOrOff(false);
        GamingConsole.increaseVolume();

        GamingConsole.onOrOff(true);
        GamingConsole.increaseVolume();
        GamingConsole.decreaseVolume();
    }
}