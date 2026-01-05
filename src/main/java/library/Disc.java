package library;

public class Disc extends LibraryItem{
    private String title;
    private double runningTime;
    private String genre;

    Disc(String title, double runningTime, String genre) {
        this.title = title;
        this.runningTime = runningTime;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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
        return title;
    }
}

class CD extends Disc {
    private String[] tracks;
    private double[] tracksRunTime;

    CD(String title, double runningTime, String genre, String[] tracks, double[] tracksRunTime){
        super(title, runningTime, genre);

        this.tracks = tracks;
        this.tracksRunTime = tracksRunTime;
    }

    public double[] getTracksRunTime() {
        return tracksRunTime;
    }

    public void setTracksRunTime(double[] tracksRunTime) {
        this.tracksRunTime = tracksRunTime;
    }

    public String[] getTracks() {
        return tracks;
    }

    public void setTracks(String[] tracks) {
        this.tracks = tracks;
    }
}

class DVD extends Disc {
    private String type; //show or movie
    private String genre;
    private int resolution;

    DVD(String title, double runningTime, String type, String genre, int resolution) {
        super(title, runningTime, genre);

        this.type = type;
        this.genre = genre;
        this.resolution = resolution;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String getGenre() {
        return genre;
    }

    @Override
    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getResolution() {
        return resolution;
    }

    public void setResolution(int resolution) {
        this.resolution = resolution;
    }
}
