/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilidades;
import modelo.Cuenta;
import modelo.CuentadeAhorro;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivos {
    private static final String DB_FILE = "MiBanco.db";

    // Punto 3e: Guardar datos al salir del sistema
    public static void guardarCuentas(List<Cuenta> cuentas) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(DB_FILE))) {
            for (Cuenta c : cuentas) {
                // Formato CSV: Tipo, Titular, NumCuenta, Saldo, NIP
                pw.println("Ahorro," + c.getTitular() + "," + c.getNumCuenta() + "," + c.getSaldo() + "," + c.getNip());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar la base de datos: " + e.getMessage());
        }
    }

    // Punto 3c: Reconstruir cuentas al abrir el archivo
    public static List<Cuenta> cargarCuentas() {
        List<Cuenta> cuentas = new ArrayList<>();
        File archivo = new File(DB_FILE);
        
        if (!archivo.exists()) {
            return cuentas; // Retorna lista vacía si es la primera vez que se abre
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    String titular = datos[1];
                    int numCuenta = Integer.parseInt(datos[2]);
                    double saldo = Double.parseDouble(datos[3]);
                    int nip = Integer.parseInt(datos[4]);
                    
                    cuentas.add(new CuentadeAhorro(titular, numCuenta, saldo, nip));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar la base de datos: " + e.getMessage());
        }
        return cuentas;
    }
}
