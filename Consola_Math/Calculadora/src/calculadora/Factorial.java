/*
 * Descripción: Clase que calcula el factorial de un número
 * entero no negativo mediante un algoritmo iterativo.
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package calculadora;

/**
 * Clase que calcula factoriales de números entre 0 y 170.
 */
public class Factorial {

    /**
     * Calcula el factorial de un número entero.
     *
     * @param n Número entero entre 0 y 170.
     * @return Factorial calculado de tipo double.
     * @throws IllegalArgumentException Si n está fuera del rango.
     */
    public static double factorial(int n) {

        // Validar que el número no sea negativo.
        if (n < 0) {
            throw new IllegalArgumentException(
                "No existe factorial para numeros negativos."
            );
        }

        // Evitar superar el límite del tipo double.
        if (n > 170) {
            throw new IllegalArgumentException(
                "El numero es demasiado grande."
            );
        }

        // Inicializar el resultado en 1 (0! = 1).
        double resultado = 1;

        // Multiplicar los números desde 1 hasta n.
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        // Devolver el factorial calculado.
        return resultado;
    }
}