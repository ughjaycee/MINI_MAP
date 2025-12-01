package controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

public class MapController {

    @FXML private ChoiceBox<String> fromFloor;
    @FXML private ChoiceBox<String> toFloor;
    @FXML private ImageView mapImage;
    @FXML private Canvas canvas;
    @FXML private Label distanceLabel;

    private double startX = -1, startY = -1;
    private double endX = -1, endY = -1;

    @FXML
    public void initialize() {
        fromFloor.getItems().addAll("Frame 1", "Frame 2", "Frame 3", "Frame 4", "Frame 5", "Frame 6", "Frame 7");
        toFloor.getItems().addAll("Frame 1", "Frame 2", "Frame 3", "Frame 4", "Frame 5", "Frame 6", "Frame 7");

        fromFloor.setOnAction(e -> loadFloor(fromFloor.getValue()));
        toFloor.setOnAction(e -> loadFloor(toFloor.getValue()));

        mapImage.addEventHandler(MouseEvent.MOUSE_CLICKED, this::mapClicked);
    }

    private void loadFloor(String floor) {
        String fileName = floor.toLowerCase().replace(" ", "") + ".png";
        mapImage.setImage(new Image("/images/" + fileName));
        clearCanvas();
    }

    private void mapClicked(MouseEvent e) {
        if (startX == -1) {
            startX = e.getX();
            startY = e.getY();
        }
        else if (endX == -1) {
            endX = e.getX();
            endY = e.getY();
            drawPath();
            calculateDistance();
        }
    }

    private void drawPath() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setStroke(javafx.scene.paint.Color.RED);
        gc.setLineWidth(3);
        gc.strokeLine(startX, startY, endX, endY);
    }

    private void calculateDistance() {
        double dx = endX - startX;
        double dy = endY - startY;
        double pixels = Math.sqrt(dx*dx + dy*dy);

        double meters = pixels / 80; // adjust scaling per your map

        distanceLabel.setText(String.format("Distance: %.2f m", meters));
    }

    @FXML
    public void resetMap() {
        startX = endX = -1;
        startY = endY = -1;
        clearCanvas();
        distanceLabel.setText("Distance: 0m");
    }

    private void clearCanvas() {
        canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }
}
