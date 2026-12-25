
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.animation.AnimationTimer;
import java.util.Random;

public class tree extends Application {

    double time = 0;
    Random random = new Random();

    @Override
    public void start(Stage stage) {

        Canvas canvas = new Canvas(700, 750);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        new AnimationTimer() {
            public void handle(long now) {

                time += 0.035;

                gc.setFill(Color.rgb(8, 9, 15));
                gc.fillRect(0, 0, 700, 750);

                // Background stars
                for (int i = 0; i < 100; i++) {
                    double x = random.nextDouble() * 700;
                    double y = random.nextDouble() * 750;

                    gc.setFill(Color.rgb(
                        180, 190, 220,
                        random.nextDouble()
                    ));

                    gc.fillOval(x, y, 2, 2);
                }

                // Christmas tree particles
                for (int y = 0; y < 320; y += 5) {

                    double width = y * 0.85;

                    for (double x = -width;
                         x <= width; x += 9) {

                        double wave =
                            Math.sin(time + x * 0.03 + y * 0.02) * 5;

                        double px = 350 + x + wave;
                        double py = 150 + y;

                        double glow = 0.6 +
                            0.4 * Math.sin(time + x * 0.1);

                        Color color;

                        if (y < 110) {
                            color = Color.rgb(180, 220, 255);
                        } else if (y < 220) {
                            color = Color.rgb(50, 255, 160);
                        } else {
                            color = Color.rgb(255, 210, 100);
                        }

                        gc.setFill(color.deriveColor(
                            0, 1, 1, Math.max(0.2, glow)
                        ));

                        gc.fillOval(px, py, 4, 4);
                    }
                }

                // Christmas tree trunk
                gc.setFill(Color.SADDLEBROWN);
                gc.fillRect(325, 470, 50, 100);

                // Glowing star
                gc.setFill(Color.GOLD);
                gc.fillOval(
                    338,
                    115 + Math.sin(time) * 4,
                    25, 25
                );

                // Ground lights
                for (int i = 0; i < 100; i++) {

                    double x = random.nextDouble() * 700;
                    double y = 590 + random.nextDouble() * 130;

                    gc.setFill(Color.rgb(255, 220, 120, 0.7));
                    gc.fillOval(x, y, 3, 3);
                }
            }
        }.start();

        Scene scene = new Scene(canvas);

        stage.setTitle("Digital Christmas Tree");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
 {
    
}
