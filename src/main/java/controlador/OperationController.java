/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import utilidades.Sesion;
import com.mycompany.proyectomibanco.App;

public class OperationController {

    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblSaldo;
    @FXML
    private TextField txtMonto;

    @FXML
    public void initialize() {
        // La pantalla cambia su título automáticamente
        lblTitulo.setText("Realizar operación: " + Sesion.tipoOperacion);
        lblSaldo.setText("Tu saldo actual: $" + Sesion.cuentaActual.getSaldo());
    }

    @FXML
    private void confirmar(ActionEvent event) {
        try {
            double monto = Double.parseDouble(txtMonto.getText());

            if (Sesion.tipoOperacion.equals("Depositar")) {
                Sesion.cuentaActual.depositar(monto);
                mostrarAlerta("Éxito", "Depósito realizado correctamente.", Alert.AlertType.INFORMATION);
                App.setRoot("Menu"); // Regresamos al menú
                
            } else if (Sesion.tipoOperacion.equals("Retirar")) {
                if (Sesion.cuentaActual.retirar(monto)) {
                    mostrarAlerta("Éxito", "Retiro exitoso. Por favor toma tu efectivo.", Alert.AlertType.INFORMATION);
                    App.setRoot("Menu");
                } else {
                    mostrarAlerta("Error", "Fondos insuficientes para realizar este retiro.", Alert.AlertType.ERROR);
                }
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Por favor ingresa una cantidad válida con números.", Alert.AlertType.WARNING);
        } catch (IOException e) {
            System.out.println("Error al regresar al menú.");
        }
    }

    @FXML
    private void volver(ActionEvent event) throws IOException {
        App.setRoot("Menu"); // Botón para cancelar y regresar
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}