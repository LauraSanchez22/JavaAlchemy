/*
 * Descripción: Calcula un término de la sucesión de Fibonacci.
 * Utiliza un algoritmo iterativo y valida el rango permitido.
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package calculadora;

/**
 * Clase que calcula términos de la sucesión de Fibonacci.
 */
public class Fibonacci {

    /**
     * Calcula el término de Fibonacci en la posición indicada.
     *
     * @param n Posición del término (0 a 92).
     * @return Valor del término de Fibonacci.
     * @throws IllegalArgumentException Si n está fuera del rango.
     */
    public static long fibo(int n) {

        // Validar que la posición esté entre 0 y 92.
        if (n < 0 || n > 92) {
            throw new IllegalArgumentException(
                "La posicion debe estar entre 0 y 92."
            );
        }

        // Casos iniciales de la sucesión.
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        // Inicializar los términos anteriores y el siguiente.
        long a = 0;
        long b = 1;
        long c = 0;

        // Calcular los términos mediante un ciclo.
        for (int i = 2; i <= n; i++) {

            // Sumar los dos términos anteriores.
            c = a + b;

            // Actualizar los valores para la siguiente iteración.
            a = b;
            b = c;
        }

        // Devolver el término calculado.
        return b;
    }
}