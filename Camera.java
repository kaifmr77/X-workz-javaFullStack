class Camera {
    static boolean isRecording;

    static boolean onOrOff() {
        if (isRecording == false) {
            isRecording = true;
            System.out.println("Camera is turned ON");
        } else if (isRecording == true) {
            isRecording = false;
            System.out.println("Camera is turned OFF");
        }
        return isRecording;
    }
	 static void increaseZoom() {
        System.out.println("increaseZoom is invoked..");
        System.out.println("no of arg:" + 0);
        if (isRecording == true) {
            if (zoomLevel < maxZoom) {
                zoomLevel = zoomLevel + 1;
                System.out.println("Zoom Level: " + zoomLevel);
            } else {
                System.out.println("Maximum zoom reached...");
            }
        } else {
            System.out.println("Camera is OFF. Please switch ON.");
        }
    }

      static void decreaseZoom() {
        System.out.println("decreaseZoom is invoked..");
        System.out.println("no of arg:" + 0);
        if (isRecording == true) {
            if (zoomLevel > minZoom) {
                zoomLevel = zoomLevel - 1;
                System.out.println("Zoom Level: " + zoomLevel);
            } else {
                System.out.println("Minimum zoom reached...");
            }
        } else {
            System.out.println("Camera is OFF. Please switch ON.");
        }
    }
}

