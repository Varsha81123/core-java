class CarMusicSystem {

    static boolean isOn = false;
    static int maxVolume = 10;
    static int currentVolume = 6;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Car Music System is ON");
        else
            System.out.println("Car Music System is OFF");
    }

    static void increaseVolume() {

        if (!isOn) {
            System.out.println("Music System OFF. Cannot increase volume");
            return;
        }

        if (currentVolume < maxVolume) {
            currentVolume++;
            System.out.println("Volume increased to " + currentVolume);
        }
    }

    static void decreaseVolume() {

        if (!isOn) {
            System.out.println("Music System OFF. Cannot decrease volume");
            return;
        }

        if (currentVolume > 0) {
            currentVolume--;
            System.out.println("Volume decreased to " + currentVolume);
        }
    }
}

class CarMusicExecutor {
    public static void main(String[] args) {

        CarMusicSystem.onOrOff(false);
        CarMusicSystem.increaseVolume();

        CarMusicSystem.onOrOff(true);
        CarMusicSystem.increaseVolume();
        CarMusicSystem.decreaseVolume();
    }
}