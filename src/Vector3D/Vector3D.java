/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vector3D;

/**
 *
 * @author mathew
 */
public class Vector3D {
    private float x;
    private float y;
    private float z;

    // Constructor
    public Vector3D(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    // a) Suma de vectores
    public Vector3D suma(Vector3D v) {
        return new Vector3D(this.x + v.x, this.y + v.y, this.z + v.z);
    }

    // b) Multiplicación por escalar
    public Vector3D multiplicar(float escalar) {
        return new Vector3D(this.x * escalar, this.y * escalar, this.z * escalar);
    }

    // c) Magnitud del vector
    public float magnitud() {
        return (float) Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }

    // d) Vector normalizado
    public Vector3D normalizar() {
        float mag = this.magnitud();
        if (mag == 0) return new Vector3D(0, 0, 0); // evita división entre 0
        return new Vector3D(this.x / mag, this.y / mag, this.z / mag);
    }

    // e) Producto escalar
    public float productoEscalar(Vector3D v) {
        return this.x * v.x + this.y * v.y + this.z * v.z;
    }

    // f) Producto vectorial
    public Vector3D productoVectorial(Vector3D v) {
        return new Vector3D(
            this.y * v.z - this.z * v.y,
            this.z * v.x - this.x * v.z,
            this.x * v.y - this.y * v.x
        );
    }

    // Métodos para acceder a las componentes (getters)
    public float getX() { return x; }
    public float getY() { return y; }
    public float getZ() { return z; }

    // Método para mostrar vector como texto
    public void imprimir() {
        System.out.println("(" + x + ", " + y + ", " + z + ")");
    }
}

    

