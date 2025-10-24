package modelo;

public class Socio {
    private String cedula;
    private String nombre;
    private String direccion;
    private Cuenta cuenta;
    private Transaccion transaccion;

    Socio(String cedula, String nombre, String direccion, Cuenta cuenta, Transaccion transaccion) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.direccion = direccion;
        this.cuenta = cuenta;
        this.transaccion = transaccion;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getCedula() {
        return cedula;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public void setTransaccion(Transaccion transaccion) {
        this.transaccion = transaccion;
    }

    public Transaccion getTransaccion() {
        return transaccion;
    }

    public void imprimir() {
        System.out.println("Cédula: " + getCedula() + "\nNombre: " + nombre + "\nDirección: " + direccion);
  
        cuenta.imprimir();
        transaccion.imprimir();
        System.out.println("-----------------------------");
    }
}