/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import utilidades.Logger;

public abstract class Cuenta {
    protected String titular;
    protected int numCuenta;
    protected double saldo;
    protected int nip;

    public Cuenta(String titular, int numCuenta, double saldo, int nip) {
        this.titular = titular;
        this.numCuenta = numCuenta;
        this.saldo = saldo;
        this.nip = nip;
    }

    public boolean validarNip(int nipIngresado) {
        return this.nip == nipIngresado;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            // Escribimos en el archivo .log
            Logger.registrarTransaccion("Depósito", numCuenta, monto);
        }
    }

    // POLIMORFISMO: Método abstracto. Las clases hijas DEBEN implementar su propia lógica.
    public abstract boolean retirar(double monto);

    // Getters
    public double getSaldo() { return saldo; }
    public String getTitular() { return titular; }
    public int getNumCuenta() { return numCuenta; }
    public int getNip() { return nip; }
}