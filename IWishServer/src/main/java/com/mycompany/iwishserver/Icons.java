package com.mycompany.iwishserver;

import java.util.Map;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.scene.shape.StrokeLineCap;
import javafx.scene.shape.StrokeLineJoin;

/** Line icons drawn in code (24 x 24 grid). Same idea as the client's Icons class. */
final class Icons {

    private static final Map<String, String> PATHS = Map.of(
            "play", "M7 4l13 8-13 8z",
            "stop", "M6 6h12v12H6z",
            "plus", "M12 5v14 M5 12h14",
            "check", "M5 12.5l4.5 4.5L19 7.5",
            "image", "M4 5h10 M4 5v14h14v-8 M4 16l4-4 3 3 2-2 5 5 M18 3v6 M15 6h6",
            "alert", "M12 3a9 9 0 1 0 0 18 9 9 0 0 0 0-18z M12 8v5 M12 16h.01");

    private Icons() {
    }

    static Node of(String name, double size, String colour) {
        SVGPath path = new SVGPath();
        path.setContent(PATHS.get(name));
        path.setFill(null);
        path.setStroke(Color.web(colour));
        path.setStrokeWidth(1.8);
        path.setStrokeLineCap(StrokeLineCap.ROUND);
        path.setStrokeLineJoin(StrokeLineJoin.ROUND);
        Rectangle box = new Rectangle(24, 24);
        box.setFill(Color.TRANSPARENT);
        Group inner = new Group(box, path);
        inner.setScaleX(size / 24.0);
        inner.setScaleY(size / 24.0);
        Group outer = new Group(inner);
        outer.setMouseTransparent(true);
        return outer;
    }
}
