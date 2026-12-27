package com.mycompany.iwishserver;

import javafx.application.Application;

/**
 * Plain entry point for the packaged server jar. Launching a class that does
 * not extend {@link Application} avoids the "JavaFX runtime components are
 * missing" error when the jar is started with {@code java -jar}.
 */
public final class Launcher {

    private Launcher() {
    }

    public static void main(String[] args) {
        Application.launch(App.class, args);
    }
}
