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
}

