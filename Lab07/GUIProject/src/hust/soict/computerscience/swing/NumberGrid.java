
package hust.soict.computerscience.swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class NumberGrid extends JFrame {
    private JTextField tfDisplay;

    public NumberGrid() {
        setTitle("Number Grid");
        setSize(300, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tfDisplay = new JTextField();
        tfDisplay.setEditable(false);
        tfDisplay.setHorizontalAlignment(JTextField.RIGHT);
        add(tfDisplay, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 3, 5, 5));

        String[] buttons = {
            "7", "8", "9",
            "4", "5", "6",
            "1", "2", "3",
            "DEL", "0", "C"
        };

        ButtonListener listener = new ButtonListener();

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(listener);
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.CENTER);
        setVisible(true);
    }

    private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();
            String currentText = tfDisplay.getText();

            if (command.equals("C")) {
                tfDisplay.setText("");
            } else if (command.equals("DEL")) {
                if (!currentText.isEmpty()) {
                    tfDisplay.setText(
                        currentText.substring(0, currentText.length() - 1)
                    );
                }
            } else {
                tfDisplay.setText(currentText + command);
            }
        }
    }

    public static void main(String[] args) {
        new NumberGrid();
    }
}
