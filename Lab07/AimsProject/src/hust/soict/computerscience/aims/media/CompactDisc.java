package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import hust.soict.computerscience.aims.exception.PlayerException;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<>();
    private static int nextId = 2000;

    public CompactDisc(String title, String category, String director, String artist, float cost) {
        super(nextId++, title, category, cost, 0, director);
        this.artist = artist;
    }
    public String getArtist() { return artist; }
    public void addTrack(Track track) {
        if (track != null && !tracks.contains(track)) tracks.add(track);
    }
    public void removeTrack(Track track) { tracks.remove(track); }
    @Override public int getLength() {
        int total = 0;
        for (Track track : tracks) total += track.getLength();
        return total;
    }
    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "CD '" + getTitle() + "' has invalid total length and cannot be played.";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing CD: " + getTitle());
        for (Track track : tracks) {
            try {
                track.play();
            } catch (PlayerException e) {
                throw new PlayerException("Cannot play CD '" + getTitle() + "' because a track is invalid: " + e.getMessage(), e);
            }
        }
    }
    @Override public String toString() {
        return "CD - " + super.toString() + " - Artist: " + artist + " - Tracks: " + tracks;
    }
}
