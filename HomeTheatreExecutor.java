class HomeTheatre {

    static boolean isOn = false;
    static int maxVolume = 10;
    static int currentVolume = 5;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Home Theatre is ON");
        else
            System.out.println("Home Theatre is OFF");
    }

    static void increaseVolume() {

        if (!isOn) {
            System.out.println("Home Theatre OFF. Cannot increase volume");
            return;
        }

        if (currentVolume < maxVolume) {
            currentVolume++;
            System.out.println("Volume increased to " + currentVolume);
        }
    }

    static void decreaseVolume() {

        if (!isOn) {
            System.out.println("Home Theatre OFF. Cannot decrease volume");
            return;
        }

        if (currentVolume > 0) {
            currentVolume--;
            System.out.println("Volume decreased to " + currentVolume);
        }
    }
}

class HomeTheatreExecutor {
    public static void main(String[] args) {

        HomeTheatre.onOrOff(false);
        HomeTheatre.increaseVolume();

        HomeTheatre.onOrOff(true);
        HomeTheatre.increaseVolume();
        HomeTheatre.decreaseVolume();
    }
}