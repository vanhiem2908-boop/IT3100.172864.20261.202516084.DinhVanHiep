package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.exception.PlayerException;

public class MediaStore extends JPanel {
    private final Media media;

    public MediaStore(Media media) {
        this.media = media;
        setLayout(new BorderLayout(5, 5));
        setBorder(BorderFactory.createEtchedBorder());

        JPanel info = new JPanel(new GridLayout(0, 1));
        info.add(new JLabel(media.getTitle()));
        info.add(new JLabel("Category: " + media.getCategory()));
        info.add(new JLabel(String.format("Cost: %.2f", media.getCost())));
        add(info, BorderLayout.CENTER);

        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(e -> {
                try {
                    ((Playable) media).play();
                    JOptionPane.showMessageDialog(this,
                            "Playing: " + media.getTitle(),
                            "Play Media", JOptionPane.INFORMATION_MESSAGE);
                } catch (PlayerException | RuntimeException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(),
                            "Playback", JOptionPane.ERROR_MESSAGE);
                }
            });
            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
            buttons.add(playButton);
            add(buttons, BorderLayout.SOUTH);
        }
    }

    public Media getMedia() {
        return media;
    }
}
