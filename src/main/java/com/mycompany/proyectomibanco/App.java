package com.mycompany.proyectomibanco;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        // Aquí le decimos a Java que cargue tu diseño "Login.fxml"
        scene = new Scene(loadFXML("Login")); 
        stage.setTitle("MiBanco - ITESS"); // El título de la ventana
        stage.setScene(scene);
        stage.show(); // Esto dibuja la ventana en tu pantalla
    }

    // Este método nos servirá más adelante para cambiar de pantalla al Menú Principal
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}