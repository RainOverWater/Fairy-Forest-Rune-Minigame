public class Rune {
    private final String imagePath;
    private final String uniqueID;

    // Each Rune has a unique ID and an image file path
    public Rune(String uniqueID, String imagePath) {
        this.uniqueID = uniqueID;
        this.imagePath = imagePath;
    }

    // Returns the path of its image
    public String getImagePath() {
        return imagePath;
    }

    // Each rune has a uniqueID to help identify and compare it
    // Returns uniqueID
    public String getID() {
        return uniqueID;
    }
}