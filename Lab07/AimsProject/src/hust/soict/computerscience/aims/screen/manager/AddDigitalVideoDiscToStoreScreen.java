package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private final JTextField title;
    private final JTextField category;
    private final JTextField director;
    private final JTextField length;
    private final JTextField cost;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store, "Add DVD");
        title = addField("Title");
        category = addField("Category");
        director = addField("Director");
        length = addField("Length (minutes)");
        cost = addField("Cost");
        setVisible(true);
    }

    @Override
    protected Media createMedia() {
        return new DigitalVideoDisc(title.getText().trim(), category.getText().trim(),
                director.getText().trim(), Integer.parseInt(length.getText().trim()),
                Double.parseDouble(cost.getText().trim()));
    }
}
