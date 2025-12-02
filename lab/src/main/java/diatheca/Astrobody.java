package diatheca;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Cursor;
import java.util.function.Consumer;

public class Astrobody extends Sprite {

    // Constants
    final double G = 6.67430e-11;

    // Required
    private double mass;
    private double radius;
    private double orbitalEccentricity;

    // Visual
    private Color surfaceColor;
    private String name;
    private String subtitle;
    private String description;

    // Self-computed
    public double x;
    public double y;
    private double volume;
    private double density;

    private double orbitalVelocity;
    private double orbitalRadius;
    private double orbitalRadiusMinor;
    private double orbitalAngle;

    private Circle visualBody;
    private Ellipse orbitalPath;
    private Consumer<Astrobody> onSelect;

    public Astrobody(double mass, double radius, double[] coordinates, Color surfaceColor, double orbitalVelocity, double orbitalRadius, double orbitalEccentricity, String name, String subtitle, String description) {
        super(coordinates[0], coordinates[1], surfaceColor);

        // Technical traits
        this.mass = mass;
        this.radius = radius;

        this.orbitalVelocity = orbitalVelocity;
        this.orbitalRadius = orbitalRadius;
        this.orbitalAngle = 0;

        this.orbitalRadiusMinor = orbitalRadius * Math.sqrt(1 - Math.pow(orbitalEccentricity, 2));

        this.ComputeVolume(radius);
        this.ComputeDensity(mass, this.volume);

        this.name = name;
        this.subtitle = subtitle;
        this.description = description;

        this.visualBody = new Circle(radius, surfaceColor);

        // Functionality for letting a planet be clickable
        this.visualBody.setCursor(Cursor.HAND);
        this.visualBody.setOnMouseClicked(e -> {
            System.out.println("Clicked: " + this.name);
            if (this.onSelect != null) {
                this.onSelect.accept(this);
            }
        });

        // Create an orbital path visual (ellipse) for this astrobody.
        this.orbitalPath = new Ellipse(this.orbitalRadius + this.radius, this.orbitalRadiusMinor + this.radius);
        this.orbitalPath.setFill(Color.TRANSPARENT);
        // Darker stroke than the body's surface color for contrast
        this.orbitalPath.setStroke(surfaceColor.deriveColor(0, 1, 0.6, 1));
        this.orbitalPath.setStrokeWidth(1.0);
        this.orbitalPath.getStrokeDashArray().addAll(6.0, 6.0);
        this.orbitalPath.setMouseTransparent(true);
            visualBody.setTranslateX(coordinates[0]);
            visualBody.setTranslateY(coordinates[1]);
            this.surfaceColor = surfaceColor;
    }

    public void CalculateOrbitalSpeed() {

    }

    public void UpdatePosition(double x, double y) {
        this.x = x;
        this.y = y;

        visualBody.setTranslateX(x);
        visualBody.setTranslateY(y);
    }

    public double GetAngle() {
        return this.orbitalAngle;
    }

    public double GetOrbitalRadius() {
        return this.orbitalRadius;
    }

    public double GetOrbitalRadiusMinor() {
        return this.orbitalRadiusMinor;
    }

    public double GetVelocity() {
        return this.orbitalVelocity;
    }

    public double GetRadius() {
        return this.radius;
    }  

    public String GetName() {
        return this.name;
    }

    public String GetSubtitle() {
        return this.subtitle;
    }

    public String GetDescription() {
        return this.description;
    }

    public Node GetVisual() {
        Group g = new Group();
        if (this.orbitalPath != null) {
            g.getChildren().add(this.orbitalPath);
        }
        g.getChildren().add(this.visualBody);
        return g;
    }

    public void setOnSelect(Consumer<Astrobody> handler) {
        this.onSelect = handler;
    }

    public Color GetSurfaceColor() {
        return this.surfaceColor;
    }

    public void SetAngle(double angle) {
        this.orbitalAngle = angle;
    }

    private void ComputeVolume(double radius) {
        this.volume = (4.0/3.0) * Math.PI * Math.pow(radius, 3);
    }

    private void ComputeDensity(double mass, double volume) {
        this.density = mass / volume;
    }
}
