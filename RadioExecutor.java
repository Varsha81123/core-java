class Radio {

    static boolean isOn = false;
    static int maxVolume = 10;
    static int currentVolume = 1;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Radio is ON");
        else
            System.out.println("Radio is OFF");
    }

    static void increaseVolume() {

        if (!isOn) {
            System.out.println("Radio is OFF. Cannot increase volume");
            return;
        }

        if (currentVolume < maxVolume) {
            currentVolume++;
            System.out.println("Radio Volume increased to " + currentVolume);
        }
    }

    static void decreaseVolume() {

        if (!isOn) {
            System.out.println("Radio is OFF. Cannot decrease volume");
            return;
        }

        if (currentVolume > 0) {
            currentVolume--;
            System.out.println("Radio Volume decreased to " + currentVolume);
        }
    }
}

class RadioExecutor {
    public static void main(String[] args) {

        Radio.onOrOff(false);
        Radio.increaseVolume();

        Radio.onOrOff(true);
        Radio.increaseVolume();
        Radio.decreaseVolume();
    }
}