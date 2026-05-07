package lab;


import javafx.animation.TranslateTransition;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Translate;
import javafx.util.Duration;


public class RandomCircle extends Circle {
    private boolean captured;
    private double w, h;
    private TranslateTransition anim;


    public RandomCircle(double paneW, double paneH) {
        double radius = 10 + Math.random() * 30; // make sure circle isn't too small
        setRadius(radius);
        setFill(Color.color(Math.random(), Math.random(), Math.random()));
        captured = false;


        this.w = paneW; this.h = paneH;

        double cx = radius + Math.random() * (paneW - 2 * radius), cy =  radius + Math.random() * (paneH - 2 * radius);
        setCenterX(cx); setCenterY(cy);

        anim = new TranslateTransition(Duration.seconds(.6 + Math.random() * 3), this);
        anim.setToX(paneW / 2 - cx); anim.setToY(paneH / 2 - cy);
        anim.setCycleCount(TranslateTransition.INDEFINITE);
        anim.setAutoReverse(true);
        anim.play();
    }


    public void sendToCenter(double paneW, double paneH) {
        anim.stop(); captured = true;
        double x = paneW/2, y  = paneH/2;

        TranslateTransition cc = new TranslateTransition(Duration.seconds(0.5), this);
        cc.setToX(x - getCenterX()); cc.setToY(y - getCenterY());
        cc.play();
    }

    public boolean isCaptured() {return captured;}
}