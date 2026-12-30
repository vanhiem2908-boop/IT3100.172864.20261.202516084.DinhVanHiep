package hust.soict.computerscience.aims.media;

import java.util.Objects;
import hust.soict.computerscience.aims.exception.PlayerException;

public class Track implements Playable {
    private String title;
    private int length;

    public Track(String title, int length) { this.title = title; this.length = length; }
    public String getTitle() { return title; }
    public int getLength() { return length; }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "Track '" + title + "' has invalid length and cannot be played.";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing track: " + title + " (" + length + " minutes)");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Track)) return false;
        Track other = (Track) obj;
        return length == other.length && Objects.equals(title, other.title);
    }
    @Override public int hashCode() { return Objects.hash(title, length); }
    @Override public String toString() { return title + " (" + length + " minutes)"; }
}
