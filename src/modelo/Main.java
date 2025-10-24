/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */
public class Main {
    public static void main(String[] args) {
        
        Cuenta c1 = new Cuenta("C001", 1500.0, "Ahorros");
        Transaccion t1 = new Transaccion("T001", "Depósito", 100.0);
        Socio s1 = new Socio("1002546581", "Ana Torres", "Urcuquí", c1, t1);

        Cuenta c2 = new Cuenta("C002", 3000.0, "Corriente");
        Transaccion t2 = new Transaccion("T002", "Retiro", 50.0);
        Socio s2 = new Socio("1004267579", "Luis Mena", "Ibarra", c2, t2);

        Cuenta c3 = new Cuenta("C003", 500.0, "Ahorros");
        Transaccion t3 = new Transaccion("T003", "Transferencia", 200.0);
        Socio s3 = new Socio("1002154853", "Carlos Ruiz", "Otavalo", c3, t3);

        s1.imprimir();
        s2.imprimir();
        s3.imprimir();
    }
}
