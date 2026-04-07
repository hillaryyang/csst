package lab;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.animation.TranslateTransition;                                  
import javafx.util.Duration;                                                  

public class RandomCircle extends Circle {
    private boolean captured;
    private double w, h;
    private TranslateTransition animation;

    public RandomCircle(double paneW, double paneH) {
        double radius = 4 + Math.random() * 30;
        setRadius(radius);
        setFill(Color.color(Math.random(), Math.random(), Math.random()));
        captured = false;
        this.w = paneW; this.h = paneH;

        setCenterX(radius + Math.random() * (paneW - 2 * radius));    
        setCenterY(radius + Math.random() * (paneH - 2 * radius));     
        
        double targetX = radius + Math.random() * (paneW - 2 * radius);
        double targetY = radius + Math.random() * (paneH - 2 * radius);

        TranslateTransition tt = new TranslateTransition(Duration.seconds(.1 + Math.random() * 3), this);
        tt.setToX(targetX - getCenterX());
        tt.setToY(targetY - getCenterY());
        tt.setCycleCount(TranslateTransition.INDEFINITE);
        tt.setAutoReverse(true);
        tt.play();                                                  
    }

    public boolean isCaptured() {
        return captured;
    }

    public void setCaptured(boolean captured) {
        this.captured = captured;
    }
}
