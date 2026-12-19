/*
 * Descripción: Conversor entre sistemas numéricos
 * binario, octal, decimal y hexadecimal.
 * Incluye métodos de conversión y validación.
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package calculadora;

import java.math.BigInteger;

/**
 * Clase que permite convertir y validar números
 * de diferentes sistemas numéricos.
 */
public class Conversor_Sistemas {

    // =====================================
    // CONVERSIÓN GENERAL
    // =====================================

    /**
     * Convierte un número entre las bases 2, 8, 10 y 16.
     *
     * @param numero Número que se desea convertir.
     * @param baseOrigen Base numérica original.
     * @param baseDestino Base numérica de destino.
     * @return Número convertido como String.
     * @throws NumberFormatException Si el número o la base no son válidos.
     */
    public static String convertir(
            String numero,
            int baseOrigen,
            int baseDestino) {

        // Verificar que el número no esté vacío.
        if (numero == null || numero.trim().isEmpty()) {
            throw new NumberFormatException(
                "El numero no puede estar vacio."
            );
        }

        // Validar las bases numéricas.
        if (!baseValida(baseOrigen) || !baseValida(baseDestino)) {
            throw new NumberFormatException(
                "Base numerica no valida."
            );
        }

        // Interpretar el número en su base de origen.
        BigInteger decimal = new BigInteger(
            numero.trim(),
            baseOrigen
        );

        // Convertir a la base de destino.
        return decimal.toString(baseDestino).toUpperCase();
    }

    /**
     * Comprueba que la base sea 2, 8, 10 o 16.
     *
     * @param base Base numérica.
     * @return true si la base es válida.
     */
    private static boolean baseValida(int base) {

        return base == 2 ||
               base == 8 ||
               base == 10 ||
               base == 16;
    }


    // =====================================
    // DECIMAL A OTROS SISTEMAS
    // =====================================

    /**
     * Convierte un número decimal a binario.
     *
     * @param decimal Número decimal.
     * @return Representación binaria.
     */
    public static String decimalBinario(int decimal) {

        return Integer.toString(decimal, 2);
    }

    /**
     * Convierte un número decimal a octal.
     *
     * @param decimal Número decimal.
     * @return Representación octal.
     */
    public static String decimalOctal(int decimal) {

        return Integer.toString(decimal, 8);
    }

    /**
     * Convierte un número decimal a hexadecimal.
     *
     * @param decimal Número decimal.
     * @return Representación hexadecimal.
     */
    public static String decimalHexadecimal(int decimal) {

        // Utilizar BigInteger para números negativos.
        if (decimal < 0) {

            return BigInteger.valueOf(decimal)
                    .toString(16)
                    .toUpperCase();
        }

        return Integer.toHexString(decimal).toUpperCase();
    }


    // =====================================
    // BINARIO A DECIMAL
    // =====================================

    /**
     * Convierte un número binario a decimal.
     *
     * @param binario Número binario.
     * @return Valor decimal.
     * @throws NumberFormatException Si el número no es válido.
     */
    public static int binarioDecimal(int binario) {

        // Validar los dígitos binarios.
        if (!validarBinario(binario)) {
            throw new NumberFormatException(
                "Numero binario no valido."
            );
        }

        return Integer.parseInt(
            String.valueOf(binario),
            2
        );
    }


    // =====================================
    // OCTAL A DECIMAL
    // =====================================

    /**
     * Convierte un número octal a decimal.
     *
     * @param octal Número octal.
     * @return Valor decimal.
     * @throws NumberFormatException Si el número no es válido.
     */
    public static int octalDecimal(int octal) {

        // Validar los dígitos octales.
        if (!validarOctal(octal)) {
            throw new NumberFormatException(
                "Numero octal no valido."
            );
        }

        return Integer.parseInt(
            String.valueOf(octal),
            8
        );
    }


    // =====================================
    // HEXADECIMAL A DECIMAL
    // =====================================

    /**
     * Convierte un número hexadecimal a decimal.
     *
     * @param hexadecimal Número hexadecimal.
     * @return Valor decimal.
     * @throws NumberFormatException Si el número no es válido.
     */
    public static int hexadecimalDecimal(String hexadecimal) {

        // Validar los caracteres hexadecimales.
        if (!validarHexadecimal(hexadecimal)) {
            throw new NumberFormatException(
                "Numero hexadecimal no valido."
            );
        }

        return Integer.parseInt(
            hexadecimal,
            16
        );
    }


    // =====================================
    // VALIDACIONES
    // =====================================

    /**
     * Valida un número entero decimal.
     *
     * @param decimal Número entero.
     * @return true para cualquier valor int.
     */
    public static boolean validarDecimal(int decimal) {

        return true;
    }

    /**
     * Valida un número binario entero.
     *
     * @param binario Número binario.
     * @return true si contiene únicamente 0 y 1.
     */
    public static boolean validarBinario(int binario) {

        return validarBinario(String.valueOf(binario));
    }

    /**
     * Valida una cadena binaria.
     *
     * @param binario Cadena binaria.
     * @return true si contiene únicamente 0 y 1.
     */
    public static boolean validarBinario(String binario) {

        // Validar mediante una expresión regular.
        return binario != null &&
               binario.matches("[01]+");
    }

    /**
     * Valida un número octal entero.
     *
     * @param octal Número octal.
     * @return true si contiene dígitos del 0 al 7.
     */
    public static boolean validarOctal(int octal) {

        return validarOctal(String.valueOf(octal));
    }

    /**
     * Valida una cadena octal.
     *
     * @param octal Cadena octal.
     * @return true si contiene dígitos del 0 al 7.
     */
    public static boolean validarOctal(String octal) {

        // Comprobar los dígitos mediante una expresión regular.
        return octal != null &&
               octal.matches("[0-7]+");
    }

    /**
     * Valida una cadena hexadecimal.
     *
     * @param hexadecimal Cadena hexadecimal.
     * @return true si contiene caracteres del 0 al 9 y A-F.
     */
    public static boolean validarHexadecimal(String hexadecimal) {

        return hexadecimal != null &&
               hexadecimal.matches("[0-9a-fA-F]+");
    }

    /**
     * Valida una cadena decimal entera.
     *
     * @param decimal Cadena decimal.
     * @return true si representa un entero decimal válido.
     */
    public static boolean validarDecimal(String decimal) {

        // Permitir números positivos y negativos.
        return decimal != null &&
               decimal.matches("-?[0-9]+");
    }
}