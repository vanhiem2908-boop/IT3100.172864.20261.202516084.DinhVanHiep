
package hust.soict.computerscience.swing;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SwingAccumulator extends JFrame {
    private JTextField tfInput;
    private JTextField tfOutput;
    private int sum = 0;

    public SwingAccumulator() {
        Container cp = getContentPane();
        cp.setLayout(new GridLayout(2, 2));

        cp.add(new JLabel("Enter an Integer:"));
        tfInput = new JTextField(10);
        cp.add(tfInput);

        tfInput.addActionListener(new TFInputListener());

        cp.add(new JLabel("The Accumulated Sum is:"));
        tfOutput = new JTextField(10);
        tfOutput.setEditable(false);
        cp.add(tfOutput);

        setTitle("Swing Accumulator");
        setSize(350, 120);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private class TFInputListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String input = tfInput.getText().trim();

            try {
                int number = Integer.parseInt(input);
                sum += number;
                tfInput.setText("");
                tfOutput.setText(String.valueOf(sum));
            } catch (NumberFormatException ex) {
                tfInput.setText("");
                tfOutput.setText("Invalid number");
            }
        }
    }

    public static void main(String[] args) {
        new SwingAccumulator();
    }
}
