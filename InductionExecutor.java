class InductionStove {

    static boolean isOn = false;
    static int maxPower = 10;
    static int currentPower = 3;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Induction Stove is ON");
        else
            System.out.println("Induction Stove is OFF");
    }

    static void increasePower() {

        if (!isOn) {
            System.out.println("Stove is OFF. Cannot increase power");
            return;
        }

        if (currentPower < maxPower) {
            currentPower++;
            System.out.println("Power increased to " + currentPower);
        }
    }

    static void decreasePower() {

        if (!isOn) {
            System.out.println("Stove is OFF. Cannot decrease power");
            return;
        }

        if (currentPower > 0) {
            currentPower--;
            System.out.println("Power decreased to " + currentPower);
        }
    }
}

class InductionExecutor {
    public static void main(String[] args) {

        InductionStove.onOrOff(false);
        InductionStove.increasePower();

        InductionStove.onOrOff(true);
        InductionStove.increasePower();
        InductionStove.decreasePower();
    }
}