package library;

abstract public class Disc extends LibraryItem{
    private double runningTime;
    private String genre;

    Disc(String title, double runningTime, String genre, int amount) {
        super(title, amount);
        this.runningTime = runningTime;
        this.genre = genre;
    }

    public double getRunningTime() {
        return runningTime;
    }

    public void setRunningTime(double runningTime) {
        this.runningTime = runningTime;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }


}

class CD extends Disc {
    private String artist;
    private int numOfTracks;

    CD(String title, String artist, double runningTime, String genre, int numOfTracks, String type, int amount){
        super(title, runningTime, genre, amount);

        this.numOfTracks = numOfTracks;
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public int getNumOfTracks() {
        return numOfTracks;
    }

    public void setNumOfTracks(int numOfTracks) {
        this.numOfTracks = numOfTracks;
    }

    @Override
    public String toString() {
        return getTitle() + " by " + getArtist();
    }

    @Override
    public CD createANewItem(int quantity, String title){

    }
}

class DVD extends Disc {
    private String format; //show or movie
    private int resolution;

    DVD(String title, double runningTime, String format, String genre, int resolution, int amount) {
        super(title, runningTime, genre, amount);

        this.format = format;
        this.resolution = resolution;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public int getResolution() {
        return resolution;
    }

    public void setResolution(int resolution) {
        this.resolution = resolution;
    }

    public String toString() {
        return getTitle();
    }
}
