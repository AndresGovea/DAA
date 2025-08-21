import java.util.Scanner;

public class Solution {

    static class Resultado {
        double x1, x2;

        Resultado(double x1, double x2) {
            this.x1 = x1;
            this.x2 = x2;
        }
    }

    public static double discriminate(double a, double b, double c) {
        return Math.sqrt(b * b - (4 * a * c));
    }

    public static Resultado raicesCuadradas(double a, double b, double c) {
        double d = discriminate(a, b, c);
        double x1 = (-b + d) / (2 * a);
        double x2 = (-b - d) / (2 * a);

        return new Resultado(x1, x2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Coeficiente de grado 2");
        double coeficienteA = sc.nextDouble();
        System.out.println("Coeficiente de grado 1");
        double coeficienteB = sc.nextDouble();
        System.out.println("Coeficiente de grado 0");
        double coeficienteC = sc.nextDouble();

        Resultado resultado = raicesCuadradas(coeficienteA, coeficienteB, coeficienteC);

        System.out.println("Resultado de la primera variable: " + resultado.x1);
        System.out.println("Resultado de la segunda variable: " + resultado.x2);

        sc.close();
    }
}