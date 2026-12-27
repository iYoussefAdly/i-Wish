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

    private static final String FRIEND_WISHLIST_OPEN
            = "/com/mycompany/iwishclient/audio/wishlist-open.m4a";
    private static final String CHIP_IN
            = "/com/mycompany/iwishclient/audio/chip-in.m4a";
    private static final double VOLUME = 0.9;

    private static MediaPlayer friendWishlistPlayer;
    private static MediaPlayer chipInPlayer;

    private Sound() {
    }

    /**
     * Plays the friend-wishlist sound from the beginning. It plays only while
     * that screen is open; {@link #stopFriendWishlist()} is called when the
     * user navigates to another screen.
     */
    public static void friendWishlistOpened() {
        stopFriendWishlist();
        MediaPlayer player = createPlayer(FRIEND_WISHLIST_OPEN);
        if (player == null) {
            return;
        }
        friendWishlistPlayer = player;
        Runnable finish = () -> {
            if (friendWishlistPlayer == player) {
                friendWishlistPlayer = null;
            }
            dispose(player);
        };
        player.setOnEndOfMedia(finish);
        player.setOnError(finish);
        player.getMedia().setOnError(finish);
        try {
            player.play();
        } catch (RuntimeException ex) {
            finish.run();
        }
    }

    /**
     * Stops the friend-wishlist sound, e.g. when leaving that screen.
     */
    public static void stopFriendWishlist() {
        MediaPlayer player = friendWishlistPlayer;
        friendWishlistPlayer = null;
        if (player != null) {
            dispose(player);
        }
         stopChipIn();
    }

    /**
     * Stops the chip-in sound if it is currently playing.
     */
    public static void stopChipIn() {
        MediaPlayer player = chipInPlayer;
        chipInPlayer = null;
        if (player != null) {
            dispose(player);
        }
    }

    /**
     * Plays when a chip-in was accepted by the server. Stops any previous
     * friend-wishlist or chip-in sound first.
     */
    public static void chipInSent() {
        stopFriendWishlist();
        stopChipIn();
        MediaPlayer player = createPlayer(CHIP_IN);
        if (player == null) {
            return;
        }
        chipInPlayer = player;
        Runnable finish = () -> {
            if (chipInPlayer == player) {
                chipInPlayer = null;
            }
            dispose(player);
        };
        player.setOnEndOfMedia(finish);
        player.setOnError(finish);
        player.getMedia().setOnError(finish);
        try {
            player.play();
        } catch (RuntimeException ex) {
            finish.run();
        }
    }

    private static MediaPlayer createPlayer(String resourcePath) {
        String uri = mediaUri(resourcePath);
        if (uri == null) {
            return null;
        }
        try {
            Media media = new Media(uri);
            MediaPlayer player = new MediaPlayer(media);
            player.setVolume(VOLUME);
            return player;
        } catch (RuntimeException ex) {
            // Sound is a nice-to-have; keep the UI working when media fails.
            return null;
        }
    }

    private static void dispose(MediaPlayer player) {
        try {
            player.stop();
        } catch (RuntimeException ignored) {
            // Already stopped or disposed.
        }
        try {
            player.dispose();
        } catch (RuntimeException ignored) {
            // Already disposed.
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
