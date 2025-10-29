package diatheca;

import javafx.scene.shape.*;
import javafx.scene.paint.Color;

public class Sprite {
    // Visual modifiers
    private Color color;

    // Self-computed
    private double x;
    private double y;

    public Sprite(double x, double y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }
}
