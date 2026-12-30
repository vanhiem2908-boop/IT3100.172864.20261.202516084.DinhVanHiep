package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nextId = 1;

    public DigitalVideoDisc(String title) { this(title, null, null, 0, 0); }
    public DigitalVideoDisc(String category, String title, float cost) { this(title, category, null, 0, cost); }
    public DigitalVideoDisc(String director, String category, String title, float cost) { this(title, category, director, 0, cost); }
    public DigitalVideoDisc(String title, String category, String director, int length, double cost) {
        super(nextId++, title, category, (float) cost, length, director);
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "DVD '" + getTitle() + "' has invalid length and cannot be played.";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing DVD: " + getTitle() + " (" + getLength() + " minutes)");
    }

    @Override
    public String toString() {
        return "DVD - " + super.toString() + " - Director: " + getDirector() + " - Length: " + getLength();
    }
}
