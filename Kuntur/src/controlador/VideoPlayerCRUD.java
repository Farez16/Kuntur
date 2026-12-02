package controlador;

import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

public class VideoPlayerCRUD {

    private StackPane root;
    private MediaPlayer mediaPlayer;
    private MediaView mediaView;

    public VideoPlayerCRUD(String videoPath) {
        root = new StackPane();

        URL videoURL = getClass().getClassLoader().getResource(videoPath);
        if (videoURL == null) {
            System.out.println("El archivo no existe en la ruta especificada: " + videoPath);
            throw new IllegalArgumentException("El archivo no existe en la ruta especificada: " + videoPath);
        }

        URI videoUri;
        try {
            videoUri = videoURL.toURI();
            System.out.println("URI del video: " + videoUri);
        } catch (URISyntaxException e) {
            System.out.println("Error al convertir la URL a URI: " + videoURL);
            throw new RuntimeException("Error al convertir la URL a URI: " + videoURL, e);
        }

        Media media = new Media(videoUri.toString());
        mediaPlayer = new MediaPlayer(media);
        mediaView = new MediaView(mediaPlayer);

        mediaView.setFitWidth(750);
        mediaView.setFitHeight(400);
        mediaView.setPreserveRatio(true);

        root.getChildren().add(mediaView);

        mediaPlayer.setOnError(() -> {
            System.out.println("Error en la reproducción del video: " + mediaPlayer.getError().getMessage());
        });

        mediaPlayer.setOnReady(() -> {
            System.out.println("El video se ha cargado correctamente.");
        });
    }

    public void play() {
        if (mediaPlayer != null) {
            mediaPlayer.play();
        }
    }

    public void pause() {
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public void dispose() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
    }

    public StackPane getVista() {
        return root;
    }

    public MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }
    
}

