
package hust.soict.computerscience.aims.media;

import java.util.ArrayList;

public class CompactDisc extends Disc implements Playable {
    private String artist;
    private ArrayList<Track> tracks = new ArrayList<>();
    private static int nextId = 2000;

    public CompactDisc(String title, String category, String director,
                       String artist, float cost) {
        super(nextId++, title, category, cost, 0, director);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void addTrack(Track track) {
        if (tracks.contains(track)) {
            System.out.println("Track already exists.");
        } else {
            tracks.add(track);
            System.out.println("Track added.");
        }
    }

    public void removeTrack(Track track) {
        if (tracks.remove(track)) {
            System.out.println("Track removed.");
        } else {
            System.out.println("Track does not exist.");
        }
    }

    @Override
    public int getLength() {
        int total = 0;
        for (Track track : tracks) {
            total += track.getLength();
        }
        return total;
    }

    @Override
    public void play() {
        if (getLength() <= 0) {
            System.out.println("CD cannot be played.");
            return;
        }
        System.out.println("Playing CD: " + getTitle());
        for (Track track : tracks) {
            track.play();
        }
    }

    @Override
    public String toString() {
        return "CD - " + super.toString()
                + " - Artist: " + artist
                + " - Tracks: " + tracks;
    }
}

