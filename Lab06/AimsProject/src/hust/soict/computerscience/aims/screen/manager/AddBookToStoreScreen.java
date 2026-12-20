package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private final JTextField title;
    private final JTextField category;
    private final JTextField cost;
    private final JTextField authors;

    public AddBookToStoreScreen(Store store) {
        super(store, "Add Book");
        title = addField("Title");
        category = addField("Category");
        cost = addField("Cost");
        authors = addField("Authors (comma separated)");
        setVisible(true);
    }

    @Override
    protected Media createMedia() {
        Book book = new Book(title.getText().trim(), category.getText().trim(),
                Float.parseFloat(cost.getText().trim()));
        for (String author : authors.getText().split(",")) {
            if (!author.trim().isEmpty()) book.addAuthor(author.trim());
        }
        return book;
    }
}
