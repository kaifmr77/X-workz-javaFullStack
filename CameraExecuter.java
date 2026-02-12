class CameraExecuter {
    public static void main(String[] args) {
        boolean refOn = Camera.onOrOff();
        System.out.println("Camera status: " + refOn);
      //  boolean refOff = Camera.onOrOff();
        
		//System.out.println("Camera status: " + refOff);
		
		Camera.increaseZoom();
        Camera.decreaseZoom();
    }
}