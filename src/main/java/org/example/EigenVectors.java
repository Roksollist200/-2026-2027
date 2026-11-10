package org.example;

public class EigenVectors {
    public void calculateEigenValues(double a, double b, double c, double d, double lambda1, double lambda2) {
        System.out.println("\nСобственные векторы:");
        calculateVector(a, b, c, d, lambda1, 1.0);
        calculateVector(a, b, c, d, lambda2, 1.0);
    }

    private void calculateVector(double a, double b, double c, double d, double lambda, double constantTerm) {
        double h1 = constantTerm;
        double h2;

        if (Math.abs(b) > 1e-10) {
            // Если b != 0, считаем через первое уравнение
            h2 = -(a - lambda) * h1 / b;
        } else if (Math.abs(c) > 1e-10) {
            // Если b == 0, но c != 0, используем второе уравнение:
            // c*h1 + (d - lambda)*h2 = 0  =>  h2 = -c*h1 / (d - lambda)
            if (Math.abs(d - lambda) > 1e-10) {
                h2 = -c * h1 / (d - lambda);
            } else {
                h2 = 0;
            }
        } else {
            h2 = 0;
        }

        System.out.printf("Вектор для lambda = %.4f: h = (%.4f, %.4f)%n", lambda, h1, h2);
    }
}
