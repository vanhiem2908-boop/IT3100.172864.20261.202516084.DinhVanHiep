package hust.soict.computerscience.swing;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
public class AWTAccumulator extends Frame {
    private TextField tfInput;
    private TextField tfOutput;
    private int sum = 0;
    public AWTAccumulator() {
        setLayout(new GridLayout(2, 2, 5, 5));
        add(new Label("Enter an integer:"));
        tfInput = new TextField(10);
        add(tfInput);
        add(new Label("The accumulated sum is:"));
        tfOutput = new TextField(10);
        tfOutput.setEditable(false);
        add(tfOutput);
        tfInput.addActionListener(new TextFieldListener());
        setTitle("AWT Accumulator");
        setSize(350, 120);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
        setVisible(true);
    }
    private class TextFieldListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int number = Integer.parseInt(tfInput.getText());
            sum += number;
            tfInput.setText("");
            tfOutput.setText(String.valueOf(sum));
        }
    }
    public static void main(String[] args) {
        new AWTAccumulator();
    }
}

