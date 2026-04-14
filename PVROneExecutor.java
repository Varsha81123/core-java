class PVROneExecutor {
    public static void main(String[] args) {

        PVR pvr = new PVR();
        pvr.pvrId = 1;
        pvr.location = "Bengaluru";
        pvr.totalScreens = 5;

        Screen screen = new Screen();
        screen.screenId = 101;
        screen.type = "IMAX";
        screen.seatingCapacity = 250;

        pvr.screen = screen;

        pvr.getPVRDetails();
    }
}