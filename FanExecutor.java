class Fan {

    static boolean isOn = false;
    static int maxSpeed = 10;
    static int currentSpeed = 3;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Fan is ON");
        else
            System.out.println("Fan is OFF");
    }

    static void increaseSpeed() {

        if (!isOn) {
            System.out.println("Fan is OFF. Cannot increase speed");
            return;
        }

        if (currentSpeed < maxSpeed) {
            currentSpeed++;
            System.out.println("Fan speed increased to " + currentSpeed);
        }
    }

    static void decreaseSpeed() {

        if (!isOn) {
            System.out.println("Fan is OFF. Cannot decrease speed");
            return;
        }

        if (currentSpeed > 0) {
            currentSpeed--;
            System.out.println("Fan speed decreased to " + currentSpeed);
        }
    }
}

class FanExecutor {
    public static void main(String[] args) {

        Fan.onOrOff(false);
        Fan.increaseSpeed();

        Fan.onOrOff(true);
        Fan.increaseSpeed();
        Fan.decreaseSpeed();
    }
}