package diatheca;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import diatheca.Astrobody;
import diatheca.Menu;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;
    List<Astrobody> Astrobodies = new ArrayList<>();
    Astrobody UniverseCenter;

    AnimationTimer gameLoop;

    int windowX = 840;
    int windowY = 680;

    @Override
    public void start(Stage stage) throws IOException {
        double[] sunDoubles = {0, 0};
        Astrobody Sun = new Astrobody(0, 100, sunDoubles, Color.YELLOW, 0, 0, 0, "Sun", "Illuminator", "The star at the center of our solar system, the giver of light and life.");
        Astrobodies.add(Sun);
        UniverseCenter = Sun;

        // From Astronomy, we use astronomical units (AU) where 1 AU = 150 million km. 
        // Utilizing this, if we create Earth first we can dictate other planet's values
        // for distance based on this.

        double[] earthDoubles = {350, 0};
        Astrobody Earth = new Astrobody(0, 15, earthDoubles, Color.BLUE, 1.0, 350.0, 0.0167, "Earth", "Our Planet", "The third planet from the Sun and our home.");
        Astrobodies.add(Earth);

        double mercuryAU = 0.387;
        double[] mercuryDoubles = {Earth.GetOrbitalRadius() * mercuryAU, 0};
        Astrobody Mercury = new Astrobody(0, 5, mercuryDoubles, Color.GRAY, 1.59, Earth.GetOrbitalRadius() * mercuryAU, 0.206, "Mercury", "The Sun's Neighbor", "The smallest planet in our solar system and closest to the Sun.");
        Astrobodies.add(Mercury);

        double venusAU = 0.723;
        double[] venusDoubles = {Earth.GetOrbitalRadius() * venusAU, 0};
        Astrobody Venus = new Astrobody(0, 10, venusDoubles, Color.BEIGE, 1.18, Earth.GetOrbitalRadius() * venusAU, 0.007, "Venus", "The Hothouse", "The second planet from the Sun, famous for its extreme temperatures and dense atmosphere.");
        Astrobodies.add(Venus);

        double marsAU = 1.524;
        double[] marsDoubles = {Earth.GetOrbitalRadius() * marsAU, 0};
        Astrobody Mars = new Astrobody(0, 12, marsDoubles, Color.RED, 0.808, Earth.GetOrbitalRadius() * marsAU, 0.0934, "Mars", "The Red Planet", "The fourth planet from the Sun, known for its red appearance.");
        Astrobodies.add(Mars);

        double jupiterAU = 5.203;
        double[] jupiterDoubles = {Earth.GetOrbitalRadius() * jupiterAU, 0};
        Astrobody Jupiter = new Astrobody(0, 30, jupiterDoubles, Color.ORANGE, 0.434, Earth.GetOrbitalRadius() * jupiterAU, 0.0489, "Jupiter", "The Solar Giant", "The fifth planet from the Sun, known for its massive size and Great Red Spot.");
        Astrobodies.add(Jupiter);

        Pane visualPane = new Pane();
        visualPane.setStyle("-fx-background-color: #000;");

        scene = new Scene(visualPane, windowX, windowY);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());

        Menu myMenu = new Menu(400, 700);
        myMenu.setVisible(false);
        visualPane.getChildren().add(myMenu);
        myMenu.translateXProperty().bind(scene.widthProperty().subtract(myMenu.getPrefWidth() + 100));
        myMenu.translateYProperty().bind(scene.heightProperty().divide(2).subtract(myMenu.getPrefHeight() / 2));

        for (Astrobody body : Astrobodies) {
            javafx.scene.Node node = body.GetVisual();
            if (node instanceof Group) {
                Group g = (Group) node;
                g.layoutXProperty().bind(scene.widthProperty().divide(2));
                g.layoutYProperty().bind(scene.heightProperty().divide(2));
            }

            // Clicking planets
            body.setOnSelect(bod -> {
                myMenu.setPlanetIconColor(bod.GetSurfaceColor());
                myMenu.setPlanetTitle(bod.GetName());
                myMenu.setPlanetSubtitle(bod.GetSubtitle());
                myMenu.setPlanetInformation(bod.GetDescription());
                myMenu.setVisible(true);
            });

            visualPane.getChildren().add(node);
        }
        
        stage.setScene(scene);
        stage.show();

        gameLoop = new AnimationTimer() {
            private long last = 0;
            private double doubleAngle = 0;

            double centX = UniverseCenter.x;
            double centY = UniverseCenter.y;

            public double[] calculateOrbitalPosition(Astrobody body, double angle) {
                double newX = (centX + body.GetOrbitalRadius() + body.GetRadius()) * Math.cos(angle);
                double newY = (centY + body.GetOrbitalRadiusMinor() + body.GetRadius()) * Math.sin(angle);

                double[] packedCoords = {newX, newY};
                return packedCoords;
            }

            @Override
            public void handle(long now) {
                if (last == 0) {
                    last = now;
                    return;
                }

                double deltaSeconds = (now - last) / 1000000000.0;
                last = now;

                for (int i = 1; i < Astrobodies.size(); i++) {
                    Astrobody currBody = Astrobodies.get(i);

                    // Apply gravity and update position
                    doubleAngle = currBody.GetAngle() + currBody.GetVelocity() * deltaSeconds;
                    currBody.SetAngle(doubleAngle);

                    double[] currCoords = calculateOrbitalPosition(currBody, doubleAngle);
                    double newX = currCoords[0];
                    double newY = currCoords[1];

                    currBody.UpdatePosition(newX, newY);
                }
            }
        };
        gameLoop.start();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch(args);
    }

}