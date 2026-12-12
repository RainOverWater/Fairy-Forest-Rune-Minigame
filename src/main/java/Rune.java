public class Rune {
    private String imagePath;
    private String uniqueID;

    // Each Rune has a unique ID and an image file path
    public Rune(String uniqueID, String imagePath) {
        this.uniqueID = uniqueID;
        this.imagePath = imagePath;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getID() {
        return uniqueID;
    }

    @Override
    public String toString() {
        return uniqueID;
    }
}