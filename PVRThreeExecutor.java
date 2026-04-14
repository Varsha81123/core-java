class PVRThreeExecutor {
    public static void main(String[] args) {

        Screen screen = new Screen();
        screen.screenId = 103;
        screen.type = "Standard";
        screen.seatingCapacity = 180;

        PVR pvr = new PVR(3, "Chennai", 6, screen);

        pvr.getPVRDetails();
    }
}