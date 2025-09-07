/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AlgebraVectorial;

/**
 *
 * @author mathew
 */
public class Main {
    public static void main(String[] args) {
        // Creamos dos vectores de ejemplo
        AlgebraVectorial a = new AlgebraVectorial(2, 3, 0);
        AlgebraVectorial b = new AlgebraVectorial(-3, 2, 0);

        System.out.println("Vector a: " + a);
        System.out.println("Vector b: " + b);

        // --- Pruebas Perpendicularidad ---
        System.out.println("\n--- Perpendicularidad ---");
        System.out.println("Inciso (a) perpendicularSum: " + a.perpendicularSum(b));
        System.out.println("Inciso (b) perpendicularRes: " + a.perpendicularRes(b));
        System.out.println("Inciso (c) perpendicularMul: " + a.perpendicularMul(b));
        System.out.println("Inciso (d) perpendicularOrg: " + a.perpendicularOrg(b));

        // --- Pruebas Paralelismo ---
        AlgebraVectorial c = new AlgebraVectorial(4, 6, 0); // paralelo a (2,3,0)
        System.out.println("\n--- Paralelismo ---");
        System.out.println("Inciso (e) paralelaEscalar (a y c): " + a.paralelaEscalar(c));
        System.out.println("Inciso (f) paralelaVector (a y c): " + a.paralelaVector(c));

        // --- Proyección y Componente ---
        System.out.println("\n--- Proyeccion y Componente ---");
        System.out.println("Inciso (g) Proyección de a sobre b: " + a.proyeccion(b));
        System.out.println("Inciso (h) Componente de a en b: " + a.componente(b));
    }
}

    

