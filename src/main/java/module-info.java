module com.mycompany.proyectomibanco {
    requires javafx.controls;
    requires javafx.fxml; // Agrega esto

    // Permite que JavaFX lea tu paquete principal
    opens com.mycompany.proyectomibanco to javafx.fxml; 
    
    // IMPORTANTE: Permite que JavaFX se conecte con tus controladores
    opens controlador to javafx.fxml; 
    
    exports com.mycompany.proyectomibanco;
}