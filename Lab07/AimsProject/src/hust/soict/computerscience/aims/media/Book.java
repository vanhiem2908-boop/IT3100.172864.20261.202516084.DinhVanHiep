
package hust.soict.computerscience.aims.media;

import java.util.ArrayList;

public class Book extends Media {
    private static int nextId = 1000;
    private ArrayList<String> authors = new ArrayList<>();

    public Book(String title, String category, float cost) {
        super(nextId++, title, category, cost);
    }

    public ArrayList<String> getAuthors() {
        return authors;
    }

    public void addAuthor(String authorName) {
        if (!authors.contains(authorName)) {
            authors.add(authorName);
        }
    }

    public void removeAuthor(String authorName) {
        authors.remove(authorName);
    }

    public int getContentLength() {
        return getTitle().trim().isEmpty() ? 0
                : getTitle().trim().split("\\s+").length;
    }

    @Override
    public String toString() {
        return "Book - " + super.toString()
                + " - Authors: " + authors
                + " - Content length: " + getContentLength();
    }
}
