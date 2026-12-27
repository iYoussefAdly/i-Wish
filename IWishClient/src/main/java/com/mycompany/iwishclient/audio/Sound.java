package com.mycompany.iwishclient.audio;

import com.mycompany.iwishclient.App;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

/**
 * Short sound effects bundled with the client. Playback is best-effort: a
 * missing or unreadable audio file never interrupts the screen that plays it.
 */
public final class Sound {

    private static final String FRIEND_WISHLIST_OPEN =
            "/com/mycompany/iwishclient/audio/wishlist-open.m4a";
    private static final String CHIP_IN =
            "/com/mycompany/iwishclient/audio/chip-in.m4a";
    private static final double VOLUME = 0.9;

    private Sound() {
    }

    /** Plays when a user opens a friend's wish list. */
    public static void friendWishlistOpened() {
        play(FRIEND_WISHLIST_OPEN);
    }

    /** Plays when a chip-in was accepted by the server. */
    public static void chipInSent() {
        play(CHIP_IN);
    }

    private static void play(String resourcePath) {
        String uri = mediaUri(resourcePath);
        if (uri == null) {
            return;
        }
        try {
            Media media = new Media(uri);
            MediaPlayer player = new MediaPlayer(media);
            player.setVolume(VOLUME);
            Runnable dispose = () -> {
                try {
                    player.stop();
                } catch (RuntimeException ignored) {
                    // Already stopped or disposed.
                }
                player.dispose();
            };
            player.setOnEndOfMedia(dispose);
            player.setOnError(dispose);
            media.setOnError(dispose);
            player.play();
        } catch (RuntimeException ex) {
            // Sound is a nice-to-have; keep the UI working when media fails.
        }
    }

    /**
     * Returns a playable URI for the resource. Resources on the file system are
     * used directly; resources inside a jar are copied to a temp file first.
     */
    private static String mediaUri(String resourcePath) {
        URL resource = App.class.getResource(resourcePath);
        if (resource == null) {
            return null;
        }
        try {
            Path path = Path.of(resource.toURI());
            if (Files.isRegularFile(path)) {
                return path.toUri().toString();
            }
        } catch (Exception ignored) {
            // Fall through and copy the resource out of the jar/classpath.
        }
        try {
            int dot = resourcePath.lastIndexOf('.');
            String suffix = dot >= 0 ? resourcePath.substring(dot) : ".m4a";
            Path temp = Files.createTempFile("iwish-sound-", suffix);
            temp.toFile().deleteOnExit();
            try (InputStream in = resource.openStream()) {
                Files.copy(in, temp, StandardCopyOption.REPLACE_EXISTING);
            }
            return temp.toUri().toString();
        } catch (IOException ex) {
            return null;
        }
    }
}
