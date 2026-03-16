class Camera {

    static boolean isOn = false;
    static int maxZoom = 10;
    static int currentZoom = 2;

    static void onOrOff(boolean status) {
        isOn = status;

        if (isOn)
            System.out.println("Camera is ON");
        else
            System.out.println("Camera is OFF");
    }

    static void increaseZoom() {

        if (!isOn) {
            System.out.println("Camera is OFF. Cannot zoom in");
            return;
        }

        if (currentZoom < maxZoom) {
            currentZoom++;
            System.out.println("Zoom increased to " + currentZoom);
        }
    }

    static void decreaseZoom() {

        if (!isOn) {
            System.out.println("Camera is OFF. Cannot zoom out");
            return;
        }

        if (currentZoom > 0) {
            currentZoom--;
            System.out.println("Zoom decreased to " + currentZoom);
        }
    }
}

class CameraExecutor {
    public static void main(String[] args) {

        Camera.onOrOff(false);
        Camera.increaseZoom();

        Camera.onOrOff(true);
        Camera.increaseZoom();
        Camera.decreaseZoom();
    }
}