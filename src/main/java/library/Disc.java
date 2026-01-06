package library;

public class Disc extends LibraryItem{
    private double runningTime;
    private String genre;

    Disc(String title, double runningTime, String genre, String isbn) {
        super(title, isbn);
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

    @Override
    public String toString() {
        return getTitle() + ", ISBN " + getIsbn();
    }
}

class CD extends Disc {
    private String artist;
    private int numOfTracks;

    CD(String title, String artist, double runningTime, String genre, int numOfTracks, String isbn){
        super(title, runningTime, genre, isbn);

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
        return getTitle() + " by " + getArtist() + ", ISBN " + getIsbn();
    }
}

class DVD extends Disc {
    private String type; //show or movie
    private int resolution;

    DVD(String title, double runningTime, String type, String genre, int resolution, String isbn) {
        super(title, runningTime, genre, isbn);

        this.type = type;
        this.resolution = resolution;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getResolution() {
        return resolution;
    }

    public void setResolution(int resolution) {
        this.resolution = resolution;
    }
}
