package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public class StoreManagerScreen extends JFrame {
    private final Store store;
    private JPanel mediaPanel;

    public StoreManagerScreen(Store store) {
        this.store = store;
        setTitle("AIMS - Store Manager");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setJMenuBar(createMenuBar());
        add(createHeader(), BorderLayout.NORTH);
        add(createCenter(), BorderLayout.CENTER);
        setVisible(true);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu storeMenu = new JMenu("Store");
        JMenuItem viewStore = new JMenuItem("View Store");
        viewStore.addActionListener(e -> refreshStore());
        storeMenu.add(viewStore);

        JMenu updateMenu = new JMenu("Update Store");
        JMenuItem addBook = new JMenuItem("Add Book");
        JMenuItem addCD = new JMenuItem("Add CD");
        JMenuItem addDVD = new JMenuItem("Add DVD");

        addBook.addActionListener(e -> openAddScreen(new AddBookToStoreScreen(store)));
        addCD.addActionListener(e -> openAddScreen(new AddCompactDiscToStoreScreen(store)));
        addDVD.addActionListener(e -> openAddScreen(new AddDigitalVideoDiscToStoreScreen(store)));

        updateMenu.add(addBook);
        updateMenu.add(addCD);
        updateMenu.add(addDVD);

        menuBar.add(storeMenu);
        menuBar.add(updateMenu);
        return menuBar;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        JLabel title = new JLabel("AIMS STORE", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(24f));
        header.add(title, BorderLayout.CENTER);
        header.add(new JLabel("Store Manager", SwingConstants.RIGHT), BorderLayout.SOUTH);
        return header;
    }

    private JScrollPane createCenter() {
        mediaPanel = new JPanel(new GridLayout(0, 3, 10, 10));
        refreshStore();
        return new JScrollPane(mediaPanel);
    }

    public void refreshStore() {
        if (mediaPanel == null) return;
        mediaPanel.removeAll();
        List<Media> items = store.getItemsInStore();
        for (Media media : items) {
            mediaPanel.add(new MediaStore(media));
        }
        mediaPanel.revalidate();
        mediaPanel.repaint();
    }

    private void openAddScreen(JFrame screen) {
        dispose();
        screen.setVisible(true);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            Store store = new Store();
            store.addMedia(new DigitalVideoDisc(
                    "The Lion King", "Animation", "Roger Allers", 87, 19.95));
            store.addMedia(new Book("Java Programming", "Education", 15.0f));
            store.addMedia(new CompactDisc(
                    "The Best of Mozart", "Classical", "Various", "Mozart", 12.5f));
            new StoreManagerScreen(store);
        });
    }
}
