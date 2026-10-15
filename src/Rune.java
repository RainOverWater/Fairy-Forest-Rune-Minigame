public class Rune {
    private String imagePath;
    private String uniqueID;

    // each Rune has a uniqueID for easy calling and a file path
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
}
