class WashingMachine {

    static boolean isOn = false;
    static int maxSpeed = 10;
    static int currentSpeed = 4;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Washing Machine is ON");
        else
            System.out.println("Washing Machine is OFF");
    }

    static void increaseSpeed() {

        if (!isOn) {
            System.out.println("Machine is OFF. Cannot increase speed");
            return;
        }

        if (currentSpeed < maxSpeed) {
            currentSpeed++;
            System.out.println("Speed increased to " + currentSpeed);
        }
    }

    static void decreaseSpeed() {

        if (!isOn) {
            System.out.println("Machine is OFF. Cannot decrease speed");
            return;
        }

        if (currentSpeed > 0) {
            currentSpeed--;
            System.out.println("Speed decreased to " + currentSpeed);
        }
    }
}

class WashingMachineExecutor {
    public static void main(String[] args) {

        WashingMachine.onOrOff(false);
        WashingMachine.increaseSpeed();

        WashingMachine.onOrOff(true);
        WashingMachine.increaseSpeed();
        WashingMachine.decreaseSpeed();
    }
}