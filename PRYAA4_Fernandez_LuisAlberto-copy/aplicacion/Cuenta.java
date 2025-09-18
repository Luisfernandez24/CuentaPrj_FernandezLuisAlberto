package aplicacion;

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta { 
    // Atributos
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    public Cuenta(double pSaldo) {
        this("CuentaSinNombre", pSaldo);
    }

    public Cuenta(String nombreCuentaHabienteP, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabienteP;
        this.saldo = pSaldo;

        this.fechaCreacion = determinarFechaCreacion();

        cantCuentasCreadas++;
        this.codCuenta = this.codCuenta + cantCuentasCreadas;

        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta; 
    }

    public String getNombreCuentaHabiente() {
        return nombreCuentaHabiente;
    }

    public double getSaldo() {
        return saldo;
    }

    public static int getCantidadCuentasCreadas() {
        return cantCuentasCreadas;
    }

    
    public double depositar(double monto) {
        saldo += monto;
        cantDepositosRealizados += 1;
        return saldo; 
    }

    public double retirar(double monto) {
        if (!validarRetiro(monto)) {
            cantRetirosExitososRealizados += 1;
            saldo -= monto;
        }
        return saldo; 
    }

    private String determinarFechaCreacion() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }

    private boolean validarRetiro(double monto) {
        return monto > saldo;
    }


    public String toString() {
        String msg = "";
        msg += "========== Ficha de la Cuenta ==========\n";
        msg += "Código: " + codCuenta + "\n";
        msg += "Nombre: " + nombreCuentaHabiente + "\n";
        msg += "Fecha de Creación: " + fechaCreacion + "\n";
        msg += "Saldo actual: " + saldo + "\n";
        msg += "Depósitos realizados: " + cantDepositosRealizados + "\n";
        msg += "Retiros exitosos: " + cantRetirosExitososRealizados + "\n";
        msg += "========================================\n\n";
        return msg;
    }
}
