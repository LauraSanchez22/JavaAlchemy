/*
 * Descripción: Clase que administra una lista
 * de elementos de tipo String mediante un arreglo.
 *
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package vector;

import java.util.Arrays;

/**
 * Clase que permite agregar, eliminar, ordenar,
 * buscar y consultar elementos de una lista.
 */
public class Lista {

    // Arreglo que almacena los elementos.
    private String[] v;

    // Cantidad de elementos almacenados.
    private int pos;

    // =====================================
    // CONSTRUCTORES
    // =====================================

    /**
     * Crea una lista con capacidad de 10 elementos.
     */
    public Lista() {

        this.v = new String[10];
        this.pos = 0;
    }

    /**
     * Crea una lista con capacidad personalizada.
     *
     * @param max Capacidad máxima de la lista.
     */
    public Lista(int max) {

        // Validar que la capacidad sea positiva.
        if (max <= 0) {
            throw new IllegalArgumentException(
                "La capacidad debe ser mayor que cero."
            );
        }

        this.v = new String[max];
        this.pos = 0;
    }

    // =====================================
    // AGREGAR ELEMENTOS
    // =====================================

    /**
     * Agrega un elemento al final de la lista.
     *
     * @param item Elemento que se desea agregar.
     */
    public void add(String item) {

        // Verificar que exista espacio disponible.
        if (pos >= v.length) {

            System.out.println(
                "Error: la lista esta llena."
            );

            return;
        }

        // Validar que el elemento no sea nulo ni vacío.
        if (item == null || item.trim().isEmpty()) {

            System.out.println(
                "Error: el elemento no puede estar vacio."
            );

            return;
        }

        // Agregar el elemento y aumentar la posición.
        this.v[pos] = item;
        this.pos++;
    }

    // =====================================
    // ELIMINAR ELEMENTOS
    // =====================================

    /**
     * Elimina un elemento según su índice.
     *
     * @param index Índice del elemento que se eliminará.
     */
    public void remove(int index) {

        // Validar que el índice exista.
        if (index < 0 || index >= pos) {

            System.out.println(
                "Error: posicion incorrecta."
            );

            return;
        }

        // Desplazar los elementos hacia la izquierda.
        for (int i = index; i < pos - 1; i++) {

            this.v[i] = this.v[i + 1];
        }

        // Eliminar la referencia del último elemento.
        this.v[pos - 1] = null;

        // Disminuir la cantidad de elementos.
        this.pos--;
    }

    // =====================================
    // OBTENER TAMAÑO
    // =====================================

    /**
     * Obtiene la cantidad de elementos almacenados.
     *
     * @return Tamaño actual de la lista.
     */
    public int getSize() {

        return this.pos;
    }

    /**
     * Obtiene la capacidad máxima de la lista.
     *
     * @return Capacidad del arreglo.
     */
    public int getCapacity() {

        return this.v.length;
    }

    // =====================================
    // CONSULTAR ELEMENTOS
    // =====================================

    /**
     * Obtiene el elemento ubicado en un índice.
     *
     * @param index Índice del elemento.
     * @return Elemento almacenado.
     */
    public String getValueAt(int index) {

        // Validar que el índice esté dentro del rango.
        if (index < 0 || index >= pos) {

            throw new IndexOutOfBoundsException(
                "Indice fuera del rango."
            );
        }

        return this.v[index];
    }

    // =====================================
    // OBTENER VECTOR
    // =====================================

    /**
     * Devuelve una copia de los elementos almacenados.
     *
     * @return Arreglo con los elementos actuales.
     */
    public String[] getVector() {

        // Copiar únicamente los elementos utilizados.
        return Arrays.copyOf(this.v, this.pos);
    }

    // =====================================
    // IMPRIMIR VECTOR
    // =====================================

    /**
     * Devuelve los elementos como una cadena de texto.
     *
     * @return Representación de la lista.
     */
    public String getVectorText() {

        // Convertir el arreglo a una cadena.
        return Arrays.toString(getVector());
    }

    // =====================================
    // ORDENAR ELEMENTOS
    // =====================================

    /**
     * Ordena los elementos alfabéticamente.
     */
    public void sort() {

        // Ordenar únicamente los elementos almacenados.
        Arrays.sort(this.v, 0, this.pos,
                String.CASE_INSENSITIVE_ORDER);
    }

    // =====================================
    // BUSCAR ELEMENTOS
    // =====================================

    /**
     * Busca un elemento dentro de la lista.
     *
     * @param item Elemento que se desea buscar.
     * @return Índice del elemento o -1 si no existe.
     */
    public int indexOf(String item) {

        // Evitar búsquedas con valores nulos.
        if (item == null) {
            return -1;
        }

        // Recorrer los elementos almacenados.
        for (int i = 0; i < pos; i++) {

            // Comparar sin distinguir mayúsculas y minúsculas.
            if (this.v[i].equalsIgnoreCase(item)) {

                return i;
            }
        }

        // Devolver -1 cuando no se encuentra el elemento.
        return -1;
    }

    // =====================================
    // VERIFICAR LISTA VACÍA
    // =====================================

    /**
     * Comprueba si la lista está vacía.
     *
     * @return true si no contiene elementos.
     */
    public boolean isEmpty() {

        return this.pos == 0;
    }

    // =====================================
    // OBTENER CANTIDAD DE ELEMENTOS
    // =====================================

    /**
     * Devuelve la cantidad actual de elementos.
     *
     * @return Número de elementos almacenados.
     */
    public int size() {

        return this.pos;
    }

    // =====================================
    // REPRESENTACIÓN DE LA LISTA
    // =====================================

    /**
     * Devuelve una representación de la lista.
     *
     * @return Elementos en formato String.
     */
    @Override
    public String toString() {

        return getVectorText();
    }
}