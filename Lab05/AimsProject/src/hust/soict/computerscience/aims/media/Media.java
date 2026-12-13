package hust.soict.computerscience.aims.media;
import java.util.Objects;
public abstract class Media {
    private int id;
    private String title;
    private String category;
    private float cost;
    public Media(int id, String title, String category, float cost) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getCategory() {
        return category;
    }
    public float getCost() {
        return cost;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Media)) return false;
        Media other = (Media) obj;
        return Objects.equals(title, other.title);
    }
    @Override
    public String toString() {
        return id + " - " + title + " - " + category + " - " + cost;
    }
}
