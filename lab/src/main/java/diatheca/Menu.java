package diatheca;

import javafx.application.Platform;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class Menu extends Pane {

    private Rectangle background;
    private Circle planetIcon;
    private TextArea titleText;
    private TextArea subtitleText;
    private TextArea informationText;
    private TextArea statsText;

    private Color whiteColor = Color.web("#ffffff");
    private Color backgroundColor = Color.web("#2d2545");

    public Menu(double width, double height) {
        setPrefSize(width, height);

        background = new Rectangle(width, height);
        background.setFill(backgroundColor);
        background.setStroke(whiteColor);
        background.setArcWidth(30);
        background.setArcHeight(30);

        background.widthProperty().bind(widthProperty());
        background.heightProperty().bind(heightProperty());

        // Planet Icon
        planetIcon = new Circle(75, whiteColor);
        planetIcon.setCenterX(width / 2);
        planetIcon.setCenterY(110);

        // Title
        titleText = new TextArea("PLANET");
        titleText.setFont(Font.font("Comforttaa", 36));
        titleText.setWrapText(true);
        titleText.setPrefWidth(width - 100);
        titleText.setLayoutX(50);
        titleText.setLayoutY(230);
        titleText.setEditable(false);
        titleText.setFocusTraversable(false);

        // Subtitle
        subtitleText = new TextArea("SUBTITLE");
        subtitleText.setFont(Font.font("Comforttaa", 20));
        subtitleText.setWrapText(true);
        subtitleText.setPrefWidth(width - 100);
        subtitleText.setLayoutX(50);
        subtitleText.setLayoutY(285);
        subtitleText.setEditable(false);
        subtitleText.setFocusTraversable(false);

        // Line
        Rectangle lineA = new Rectangle(2, 2);
        lineA.setWidth(width - 100);
        lineA.setHeight(2);
        lineA.setFill(whiteColor);
        lineA.setX(50);
        lineA.setY(320);

        // Information
        informationText = new TextArea("Information goes here.");
        informationText.setFont(Font.font("Comforttaa", 14));
        informationText.setWrapText(true);
        informationText.setPrefWidth(width - 100);
        informationText.setLayoutX(50);
        informationText.setLayoutY(345);
        informationText.setEditable(false);
        informationText.setFocusTraversable(false);

        // Line 2
        Rectangle lineB = new Rectangle(2, 2);
        lineB.setWidth(width - 100);
        lineB.setHeight(2);
        lineB.setFill(whiteColor);
        lineB.setX(50);
        lineB.setY(380);

        // Stats (multiline)
        statsText = new TextArea("Radius:\nSun Distance:\nEarth Distance:");
        statsText.setFont(Font.font("Comforttaa", 14));
        statsText.setWrapText(true);
        statsText.setPrefWidth(width - 120);
        statsText.setLayoutX(50);
        statsText.setLayoutY(420);
        statsText.setEditable(false);
        statsText.setFocusTraversable(false);

        getChildren().addAll(background, planetIcon, titleText, subtitleText, lineA, informationText, lineB, statsText);

        // Auto-resize text areas to fit content and react to width/contents changes
        bindAutoHeight(titleText, width - 100);
        bindAutoHeight(subtitleText, width - 100);
        bindAutoHeight(informationText, width - 100);
        bindAutoHeight(statsText, width - 120);
    }

    private void bindAutoHeight(TextArea area, double prefWidth) {
        area.widthProperty().addListener((obs, oldW, newW) -> adjustAreaHeight(area));
        area.textProperty().addListener((obs, oldT, newT) -> adjustAreaHeight(area));
        Platform.runLater(() -> adjustAreaHeight(area));
    }

    private void adjustAreaHeight(TextArea area) {
        Text measurer = new Text(area.getText());
        measurer.setFont(area.getFont());
        double wrap = area.getWidth() - 20;
        if (wrap <= 0) wrap = area.getPrefWidth();
        measurer.setWrappingWidth(wrap);
        double h = measurer.getLayoutBounds().getHeight();
        double newPref = Math.max(28, h + 24);
        area.setPrefHeight(newPref);
    }

    public void setPlanetIconColor(Color color) {
        planetIcon.setFill(color);
    }

    public void setPlanetTitle(String title) {
        titleText.setText(title);
    }

    public void setPlanetSubtitle(String subtitle) {
        subtitleText.setText(subtitle);
    }

    public void setPlanetInformation(String info) {
        informationText.setText(info);
    }
}
