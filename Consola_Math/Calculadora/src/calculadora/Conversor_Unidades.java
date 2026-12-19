/*
 * Descripción: Clase que realiza conversiones de longitud
 * entre unidades del sistema métrico e imperial.
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package calculadora;

/**
 * Clase que convierte metros, centímetros y kilómetros
 * a yardas, pulgadas y millas, y viceversa.
 */
public class Conversor_Unidades {

    // =====================================
    // METROS A YARDAS
    // =====================================

    /**
     * Convierte metros a yardas.
     *
     * @param metros Cantidad en metros.
     * @return Cantidad equivalente en yardas.
     */
    public static double metrosYardas(double metros) {

        // 1 yarda = 0.9144 metros.
        return metros / 0.9144;
    }

    // =====================================
    // CENTÍMETROS A PULGADAS
    // =====================================

    /**
     * Convierte centímetros a pulgadas.
     *
     * @param centimetros Cantidad en centímetros.
     * @return Cantidad equivalente en pulgadas.
     */
    public static double centimetrosPulgadas(double centimetros) {

        // 1 pulgada = 2.54 centímetros.
        return centimetros / 2.54;
    }

    // =====================================
    // KILÓMETROS A MILLAS
    // =====================================

    /**
     * Convierte kilómetros a millas.
     *
     * @param km Cantidad en kilómetros.
     * @return Cantidad equivalente en millas.
     */
    public static double kmMillas(double km) {

        // 1 milla = 1.609344 kilómetros.
        return km / 1.609344;
    }

    // =====================================
    // YARDAS A METROS
    // =====================================

    /**
     * Convierte yardas a metros.
     *
     * @param yardas Cantidad en yardas.
     * @return Cantidad equivalente en metros.
     */
    public static double yardasMetros(double yardas) {

        // Multiplicar por el factor de conversión.
        return yardas * 0.9144;
    }

    // =====================================
    // PULGADAS A CENTÍMETROS
    // =====================================

    /**
     * Convierte pulgadas a centímetros.
     *
     * @param pulgadas Cantidad en pulgadas.
     * @return Cantidad equivalente en centímetros.
     */
    public static double pulgadasCentimetros(double pulgadas) {

        // Multiplicar por el factor de conversión.
        return pulgadas * 2.54;
    }

    // =====================================
    // MILLAS A KILÓMETROS
    // =====================================

    /**
     * Convierte millas a kilómetros.
     *
     * @param millas Cantidad en millas.
     * @return Cantidad equivalente en kilómetros.
     */
    public static double millasKm(double millas) {

        // Multiplicar por el factor de conversión.
        return millas * 1.609344;
    }
}