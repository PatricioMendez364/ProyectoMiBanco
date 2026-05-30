/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import utilidades.Sesion;
import com.mycompany.proyectomibanco.App;

public class MenuController {

    @FXML
    private Label lblBienvenida;

    @FXML
    private Label lblSaldo;

    // Este método se ejecuta solito en cuanto la pantalla carga
    @FXML
    public void initialize() {
        if (Sesion.cuentaActual != null) {
            lblBienvenida.setText("¡Hola, " + Sesion.cuentaActual.getTitular() + "!");
            lblSaldo.setText("Saldo actual: $" + Sesion.cuentaActual.getSaldo());
        }
    }

    @FXML
    private void depositar(ActionEvent event) throws IOException {
        Sesion.tipoOperacion = "Depositar"; // Guardamos la acción
        App.setRoot("Operacion"); // Cambiamos de pantalla
    }

    @FXML
    private void retirar(ActionEvent event) throws IOException {
        Sesion.tipoOperacion = "Retirar"; // Guardamos la acción
        App.setRoot("Operacion"); // Cambiamos de pantalla
    }

    @FXML
    private void salir(ActionEvent event) throws IOException {
        // Borramos la memoria de la sesión y regresamos al Login
        Sesion.cuentaActual = null;
        App.setRoot("Login");
    }
}
