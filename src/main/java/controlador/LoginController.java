/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.IOException;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import modelo.Cuenta;
import utilidades.GestorArchivos;
import utilidades.Sesion;
import com.mycompany.proyectomibanco.App;

public class LoginController {

    @FXML
    private TextField txtNumCuenta;

    @FXML
    private PasswordField txtNip;

    @FXML
    private void iniciarSesion(ActionEvent event) {
        System.out.println("Clic detectado. Procesando datos...");

        try {
            // 1. Validar que las cajas no estén vacías antes de leerlas
            if (txtNumCuenta.getText().isEmpty() || txtNip.getText().isEmpty()) {
                mostrarAlerta("Advertencia", "Por favor, llena ambos campos.", Alert.AlertType.WARNING);
                return;
            }

            // 2. Convertir el texto a números
            int numCuenta = Integer.parseInt(txtNumCuenta.getText());
            int nip = Integer.parseInt(txtNip.getText());

            // 3. Cargar las cuentas desde MiBanco.db
            List<Cuenta> cuentas = GestorArchivos.cargarCuentas();
            boolean cuentaEncontrada = false;

            for (Cuenta cuenta : cuentas) {
                // Verificar si los datos coinciden
                if (cuenta.getNumCuenta() == numCuenta && cuenta.validarNip(nip)) {
                    cuentaEncontrada = true;
                    
                    // Guardar los datos en la memoria temporal (Sesion)
                    Sesion.cuentaActual = cuenta;
                    
                    mostrarAlerta("Éxito", "¡Bienvenido, " + cuenta.getTitular() + "!", Alert.AlertType.INFORMATION);
                    
                    // Cambiar a la ventana del Menú Principal
                    App.setRoot("Menu");
                    break;
                }
            }

            // Si terminó de buscar y no encontró la cuenta
            if (!cuentaEncontrada) {
                mostrarAlerta("Error", "Número de cuenta o NIP incorrectos.", Alert.AlertType.ERROR);
            }

        } catch (NumberFormatException e) {
            mostrarAlerta("Error", "Ingresa solo números. Revisa que no haya espacios en blanco.", Alert.AlertType.WARNING);
        } catch (Exception e) {
            // 4. Si ocurre cualquier otro error, lo mostrará en la consola en lugar de quedarse congelado
            System.out.println("¡Error inesperado!");
            e.printStackTrace();
        }
    }

    // Método para crear las ventanitas emergentes
    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}