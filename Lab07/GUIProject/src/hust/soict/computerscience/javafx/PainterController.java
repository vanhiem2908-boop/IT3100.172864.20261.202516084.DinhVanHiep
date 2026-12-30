package hust.soict.computerscience.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

public class PainterController {
    @FXML private Pane drawingAreaPane;
    @FXML private RadioButton penRadioButton;
    @FXML private RadioButton eraserRadioButton;

    @FXML
    private void drawingAreaMouseDragged(MouseEvent event) {
        Circle dot = new Circle(event.getX(), event.getY(), eraserRadioButton.isSelected() ? 9 : 3.5);
        dot.setFill(eraserRadioButton.isSelected() ? javafx.scene.paint.Color.WHITE : javafx.scene.paint.Color.BLACK);
        drawingAreaPane.getChildren().add(dot);
    }

    @FXML
    private void clearButtonPressed() {
        drawingAreaPane.getChildren().clear();
    }
}
