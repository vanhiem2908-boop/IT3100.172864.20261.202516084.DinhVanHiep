package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private final JTextField title;
    private final JTextField category;
    private final JTextField director;
    private final JTextField artist;
    private final JTextField cost;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store, "Add CD");
        title = addField("Title");
        category = addField("Category");
        director = addField("Director");
        artist = addField("Artist");
        cost = addField("Cost");
        setVisible(true);
    }

    @Override
    protected Media createMedia() {
        return new CompactDisc(title.getText().trim(), category.getText().trim(),
                director.getText().trim(), artist.getText().trim(),
                Float.parseFloat(cost.getText().trim()));
    }
}
