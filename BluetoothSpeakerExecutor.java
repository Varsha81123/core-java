class BluetoothSpeaker {

    static boolean isOn = false;
    static int maxVolume = 10;
    static int currentVolume = 4;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Bluetooth Speaker is ON");
        else
            System.out.println("Bluetooth Speaker is OFF");
    }

    static void increaseVolume() {

        if (!isOn) {
            System.out.println("Speaker OFF. Cannot increase");
            return;
        }

        if (currentVolume < maxVolume) {
            currentVolume++;
            System.out.println("Volume increased to " + currentVolume);
        }
    }

    static void decreaseVolume() {

        if (!isOn) {
            System.out.println("Speaker OFF. Cannot decrease");
            return;
        }

        if (currentVolume > 0) {
            currentVolume--;
            System.out.println("Volume decreased to " + currentVolume);
        }
    }
}

class BluetoothSpeakerExecutor {
    public static void main(String[] args) {

        BluetoothSpeaker.onOrOff(false);
        BluetoothSpeaker.increaseVolume();

        BluetoothSpeaker.onOrOff(true);
        BluetoothSpeaker.increaseVolume();
        BluetoothSpeaker.decreaseVolume();
    }
}