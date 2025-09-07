/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AlgebraVectorial;

/**
 *
 * @author mathew
 */
public class AlgebraVectorial {
    private double x, y, z;
    private static final double EPS = 1e-9;

    // --- Sobrecarga de constructores ---
    public AlgebraVectorial() {
        this(0, 0, 0);
    }

    public AlgebraVectorial(double x, double y) {
        this(x, y, 0);
    }

    public AlgebraVectorial(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    // --- Métodos auxiliares ---
    public double modulo() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    public double productoPunto(AlgebraVectorial b) {
        return this.x * b.x + this.y * b.y + this.z * b.z;
    }

    public AlgebraVectorial productoCruz(AlgebraVectorial b) {
        double cx = this.y * b.z - this.z * b.y;
        double cy = this.z * b.x - this.x * b.z;
        double cz = this.x * b.y - this.y * b.x;
        return new AlgebraVectorial(cx, cy, cz);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }

    // --- Incisos a–d: Perpendicular ---
    public boolean perpendicularSum(AlgebraVectorial b) {
        AlgebraVectorial suma = new AlgebraVectorial(this.x + b.x, this.y + b.y, this.z + b.z);
        AlgebraVectorial resta = new AlgebraVectorial(this.x - b.x, this.y - b.y, this.z - b.z);
        return nearlyEqual(suma.modulo(), resta.modulo());
    }

    public boolean perpendicularRes(AlgebraVectorial b) {
        AlgebraVectorial ab = new AlgebraVectorial(this.x - b.x, this.y - b.y, this.z - b.z);
        AlgebraVectorial ba = new AlgebraVectorial(b.x - this.x, b.y - this.y, b.z - this.z);
        return nearlyEqual(ab.modulo(), ba.modulo());
    }

    public boolean perpendicularMul(AlgebraVectorial b) {
        return nearlyEqual(this.productoPunto(b), 0);
    }

    public boolean perpendicularOrg(AlgebraVectorial b) {
        AlgebraVectorial suma = new AlgebraVectorial(this.x + b.x, this.y + b.y, this.z + b.z);
        double lhs = suma.modulo() * suma.modulo();
        double rhs = this.modulo() * this.modulo() + b.modulo() * b.modulo();
        return nearlyEqual(lhs, rhs);
    }

    // --- Incisos e–f: Paralela ---
    public boolean paralelaEscalar(AlgebraVectorial b) {
        if (nearlyEqual(b.x, 0) || nearlyEqual(b.y, 0) || nearlyEqual(b.z, 0)) return false;
        double rx = this.x / b.x;
        double ry = this.y / b.y;
        double rz = (b.z != 0) ? this.z / b.z : rx;
        return nearlyEqual(rx, ry) && nearlyEqual(rx, rz);
    }

    public boolean paralelaVector(AlgebraVectorial b) {
        AlgebraVectorial cruz = this.productoCruz(b);
        return nearlyEqual(cruz.x, 0) && nearlyEqual(cruz.y, 0) && nearlyEqual(cruz.z, 0);
    }

    // --- Incisos g–h ---
    public AlgebraVectorial proyeccion(AlgebraVectorial b) {
        double escalar = this.productoPunto(b) / (b.modulo() * b.modulo());
        return new AlgebraVectorial(b.x * escalar, b.y * escalar, b.z * escalar);
    }

    public double componente(AlgebraVectorial b) {
        return this.productoPunto(b) / b.modulo();
    }

    // --- Función para comparar doubles ---
    private boolean nearlyEqual(double a, double b) {
        return Math.abs(a - b) < EPS;
    }
}

    

