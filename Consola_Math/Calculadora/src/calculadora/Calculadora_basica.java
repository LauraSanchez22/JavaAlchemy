/*
 * Descripción: Clase que realiza operaciones aritméticas
 * básicas y almacena el último resultado.
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package calculadora;

/**
 * Clase que permite sumar, restar, multiplicar y dividir.
 */
public class Calculadora_basica {

    // Almacena el último resultado calculado.
    private double acumulador;

    /**
     * Inicializa el acumulador.
     *
     * @param acumulador Valor inicial.
     */
    public Calculadora_basica(double acumulador) {

        this.acumulador = acumulador;
    }

    // =====================================
    // SUMA
    // =====================================

    /**
     * Suma dos números.
     *
     * @param num1 Primer número.
     * @param num2 Segundo número.
     * @return Resultado de la suma.
     */
    public double sumar(double num1, double num2) {

        // Sumar y almacenar el resultado.
        acumulador = num1 + num2;

        return acumulador;
    }

    // =====================================
    // RESTA
    // =====================================

    /**
     * Resta dos números.
     *
     * @param num1 Minuendo.
     * @param num2 Sustraendo.
     * @return Resultado de la resta.
     */
    public double restar(double num1, double num2) {

        // Restar y almacenar el resultado.
        acumulador = num1 - num2;

        return acumulador;
    }

    // =====================================
    // MULTIPLICACIÓN
    // =====================================

    /**
     * Multiplica dos números.
     *
     * @param num1 Primer factor.
     * @param num2 Segundo factor.
     * @return Resultado de la multiplicación.
     */
    public double multi(double num1, double num2) {

        // Multiplicar y almacenar el resultado.
        acumulador = num1 * num2;

        return acumulador;
    }

    // =====================================
    // DIVISIÓN
    // =====================================

    /**
     * Divide dos números y valida el divisor.
     *
     * @param num1 Dividendo.
     * @param num2 Divisor.
     * @return Resultado de la división.
     * @throws ArithmeticException Si el divisor es cero.
     */
    public double div(double num1, double num2) {

        // Evitar la división entre cero.
        if (num2 == 0) {

            throw new ArithmeticException(
                "No se puede dividir entre cero."
            );
        }

        // Dividir y almacenar el resultado.
        acumulador = num1 / num2;

        return acumulador;
    }

    // =====================================
    // OBTENER ACUMULADOR
    // =====================================

    /**
     * Obtiene el último resultado almacenado.
     *
     * @return Valor actual del acumulador.
     */
    public double getAcumulador() {

        return acumulador;
    }
}