/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vector3D;

/**
 *
 * @author mathew
 */
public class MainVector {
    public static void main(String[] args) {
        Vector3D a = new Vector3D(2, -1, 0);
        Vector3D b = new Vector3D(-3, 4, 1);

        System.out.print("Vector A = "); a.imprimir();
        System.out.print("Vector B = "); b.imprimir();

        // a) suma
        System.out.print("A + B = ");
        a.suma(b).imprimir();

        // b) multiplicación por escalar
        System.out.print("2 * A = ");
        a.multiplicar(2).imprimir();

        // c) magnitud
        System.out.println("|A| = " + a.magnitud());

        // d) normalización
        System.out.print("A normalizado = ");
        a.normalizar().imprimir();

        // e) producto escalar
        System.out.println("A · B = " + a.productoEscalar(b));

        // f) producto vectorial
        System.out.print("A × B = ");
        a.productoVectorial(b).imprimir();
    }
}

    

