package project;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Card extends ImageView {
    protected static String[] FACES = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
    protected static int HEIGHT = 130;
    private String face;

    public Card (String f) {
        face = f;
        setImage(new Image("file:cards/" + face + ".png"));
        setFitHeight(HEIGHT);
        setPreserveRatio(true);
    }

    public String getFace() { return face; }

    public int valueOf() {
        if (face.equals("A")) return 11;
        if (face.matches("[2-9]")) return Integer.parseInt(face);
        if (face.equals("10") || face.equals("J") || face.equals("Q") || face.equals("K")) return 10;

        return 0;
    }
}