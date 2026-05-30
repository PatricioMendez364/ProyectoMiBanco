/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import utilidades.Logger;

// HERENCIA: La palabra reservada 'extends' hereda los atributos de Cuenta
public class CuentadeAhorro extends Cuenta {

    public CuentadeAhorro(String titular, int numCuenta, double saldo, int nip) {
        super(titular, numCuenta, saldo, nip);
    }

    // POLIMORFISMO: Sobreescribimos el método retirar
    @Override
    public boolean retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            Logger.registrarTransaccion("Retiro Ahorro", numCuenta, monto);
            return true; // Retiro exitoso
        }
        return false; // Fondos insuficientes
    }
}
