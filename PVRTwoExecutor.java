class PVRTwoExecutor {
    public static void main(String[] args) {

        PVR pvr = new PVR();
        pvr.pvrId = 2;
        pvr.location = "Mysuru";
        pvr.totalScreens = 4;

        Screen screen = new Screen();
        screen.screenId = 102;
        screen.type = "4DX";
        screen.seatingCapacity = 200;

        boolean created = pvr.createScreen(screen);
        System.out.println(created);

        pvr.getPVRDetails();
    }
}