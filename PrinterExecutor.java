class Printer {

    static boolean isOn = false;
    static int maxInkLevel = 10;
    static int currentInkLevel = 5;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Printer is ON");
        else
            System.out.println("Printer is OFF");
    }

    static void increaseInk() {

        if (!isOn) {
            System.out.println("Printer is OFF. Cannot refill ink");
            return;
        }

        if (currentInkLevel < maxInkLevel) {
            currentInkLevel++;
            System.out.println("Ink level increased to " + currentInkLevel);
        }
    }

    static void decreaseInk() {

        if (!isOn) {
            System.out.println("Printer is OFF. Cannot use ink");
            return;
        }

        if (currentInkLevel > 0) {
            currentInkLevel--;
            System.out.println("Ink level decreased to " + currentInkLevel);
        }
    }
}

class PrinterExecutor {
    public static void main(String[] args) {

        Printer.onOrOff(false);
        Printer.increaseInk();

        Printer.onOrOff(true);
        Printer.increaseInk();
        Printer.decreaseInk();
    }
}