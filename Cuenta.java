import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;


public class Cuenta{
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas;
    
    public Cuenta(String nombreCuentaHabiente , double pSaldo){ 
        this.saldo= pSaldo;
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        cantCuentasCreadas++;
        codCuenta= "ctr-" + cantCuentasCreadas;
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        this.fechaCreacion= formatter.format(new Date());
    }
    
    
    public Cuenta(double pSaldo){
        this("Pendiente de asignar", pSaldo); 
    
    }
    
    public double depositar(double monto){
        cantDepositosRealizados ++;
        saldo+= monto;
        return this.saldo;
    }
    
    public double getSaldo(){
        return this.saldo;
    }
    
    private boolean validarRetiro (double monto){
        return monto <= this.saldo;
    }
    
    public double retirar (double monto){
        if (validarRetiro(monto) == true){
            this.saldo-=monto;
            this.cantRetirosExitososRealizados++;
        }
        return this.saldo;
    }
    
    public void setNombreCuentaHabiente(String pNombre){
        this.nombreCuentaHabiente=pNombre;
    }
    
    public String toString(){
        return "Identificacion: " + this.codCuenta +
        "\nCliente: " + this.nombreCuentaHabiente + 
        "\nSaldo: ₡" + this.saldo + 
        "\nCreada el: " + this.fechaCreacion +
        "\nDepósitos: " + this.cantDepositosRealizados +
        "\nRetiros Exitosos: " + this.cantRetirosExitososRealizados;
    }

}