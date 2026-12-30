package hust.soict.computerscience.aims.media;

import java.util.Objects;

public abstract class Media implements Comparable<Media> {
    private int id;
    private String title;
    private String category;
    private float cost;

    public Media(int id, String title, String category, float cost) {
        if (Float.isNaN(cost) || Float.isInfinite(cost) || cost < 0) throw new IllegalArgumentException("Media cost must be a non-negative finite number.");
        this.id = id; this.title = title; this.category = category; this.cost = cost;
    }
    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public float getCost() { return cost; }

    @Override
    public int compareTo(Media other) {
        if (other == null) throw new NullPointerException("Cannot compare Media with null.");
        int result = String.CASE_INSENSITIVE_ORDER.compare(title == null ? "" : title, other.title == null ? "" : other.title);
        return result != 0 ? result : Float.compare(other.cost, cost);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Media)) return false;
        Media other = (Media) obj;
        return Objects.equals(title, other.title) && Float.compare(cost, other.cost) == 0;
    }
    @Override public int hashCode() { return Objects.hash(title, cost); }
    @Override public String toString() { return id + " - " + title + " - " + category + " - " + cost; }
}
