package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

public abstract class AddItemToStoreScreen extends JFrame {
    protected final Store store;
    private final JPanel fieldsPanel = new JPanel(new GridLayout(0, 2, 8, 8));

    protected AddItemToStoreScreen(Store store, String screenTitle) {
        this.store = store;
        setTitle(screenTitle);
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setJMenuBar(createMenuBar());
        add(fieldsPanel, BorderLayout.CENTER);
        add(createButtons(), BorderLayout.SOUTH);
    }

    protected JTextField addField(String label) {
        fieldsPanel.add(new JLabel(label));
        JTextField field = new JTextField();
        fieldsPanel.add(field);
        return field;
    }

    protected abstract Media createMedia();

    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu storeMenu = new JMenu("Store");
        JMenuItem view = new JMenuItem("View Store");
        view.addActionListener(e -> returnToStore());
        storeMenu.add(view);

        JMenu update = new JMenu("Update Store");
        JMenuItem addBook = new JMenuItem("Add Book");
        JMenuItem addCD = new JMenuItem("Add CD");
        JMenuItem addDVD = new JMenuItem("Add DVD");
        addBook.addActionListener(e -> switchScreen(new AddBookToStoreScreen(store)));
        addCD.addActionListener(e -> switchScreen(new AddCompactDiscToStoreScreen(store)));
        addDVD.addActionListener(e -> switchScreen(new AddDigitalVideoDiscToStoreScreen(store)));
        update.add(addBook);
        update.add(addCD);
        update.add(addDVD);
        bar.add(storeMenu);
        bar.add(update);
        return bar;
    }

    private JPanel createButtons() {
        JPanel panel = new JPanel();
        JButton add = new JButton("Add to Store");
        JButton cancel = new JButton("Cancel");
        add.addActionListener(e -> {
            Media media = createMedia();
            if (media != null) {
                store.addMedia(media);
                JOptionPane.showMessageDialog(this, "Media added to store.");
                returnToStore();
            }
        });
        cancel.addActionListener(e -> returnToStore());
        panel.add(add);
        panel.add(cancel);
        return panel;
    }

    private void switchScreen(JFrame screen) {
        dispose();
        screen.setVisible(true);
    }

    private void returnToStore() {
        dispose();
        new StoreManagerScreen(store);
    }
}
