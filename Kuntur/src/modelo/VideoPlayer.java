package modelo;

import controlador.VideoPlayerCRUD;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class VideoPlayer extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Ruta del archivo de video
        String videoPath = ""; // Cambia esto a la ruta de tu archivo
        // Crear el controlador que inicializa la vista
        VideoPlayerCRUD controlador = new VideoPlayerCRUD(videoPath);

        // Crear la escena con el contenedor de la vista
        Scene scene = new Scene(controlador.getVista(), 400, 400); // Ajustar el tamaño según sea necesario

        // Configurar el escenario
        primaryStage.setTitle("Mi Aplicación con Video");
        primaryStage.setScene(scene);
        primaryStage.setOnCloseRequest(event -> {
            controlador.dispose(); // Liberar recursos del MediaPlayer
            primaryStage.close();
        });
        primaryStage.show();
    }

}
