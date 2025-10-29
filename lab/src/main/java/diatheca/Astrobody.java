package diatheca;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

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

    public Astrobody(double mass, double radius, double[] coordinates, Color surfaceColor, double orbitalVelocity, double orbitalRadius, double orbitalEccentricity, String name) {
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
        this.visualBody = new Circle(radius, surfaceColor);

        System.out.println(coordinates[0]);
        System.out.println(this.x);

        visualBody.setTranslateX(coordinates[0]);
        visualBody.setTranslateY(coordinates[1]);

        // Visual traits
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

    public Circle GetVisual() {
        return this.visualBody;
    }

    public void SetAngle(double angle) {
        System.out.println("Setting angle to: " + angle);
        this.orbitalAngle = angle;
    }

    private void ComputeVolume(double radius) {
        this.volume = (4/3) * Math.PI * Math.pow(radius, 3);
    }

    private void ComputeDensity(double mass, double volume) {
        this.density = mass / volume;
    }
}
