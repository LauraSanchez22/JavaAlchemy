/*
 * Descripción: Programa principal para administrar
 * una lista de nombres mediante un menú interactivo.
 *
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package vector;

import java.util.Scanner;

/**
 * Clase principal que permite agregar, eliminar,
 * ordenar, imprimir y buscar elementos.
 */
public class Main {

    public static void main(String[] args) {

        // Crear una lista con capacidad para 10 elementos.
        Lista ln = new Lista(10);

        // Agregar elementos iniciales.
        ln.add("Audifonos");
        ln.add("Tableta");
        ln.add("Computadora");
        ln.add("Mouse");
        ln.add("Teclado");

        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        // Mostrar el menú hasta seleccionar la opción 6.
        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Agregar elementos");
            System.out.println("2. Eliminar elementos");
            System.out.println("3. Ordenar elementos");
            System.out.println("4. Imprimir lista");
            System.out.println("5. Buscar elemento");
            System.out.println("6. Salir");

            System.out.print("Seleccione una opcion: ");

            // Validar que la opción sea un número entero.
            try {
                opcion = Integer.parseInt(
                    sc.nextLine().trim()
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: ingrese un numero valido."
                );
                continue;
            }

            switch (opcion) {

                // =====================================
                // AGREGAR ELEMENTOS
                // =====================================

                case 1:

                    // Verificar si la lista está llena.
                    if (ln.getSize() >= ln.getCapacity()) {

                        System.out.println(
                            "La lista esta llena."
                        );

                    } else {

                        System.out.print(
                            "Ingrese el nombre que desea agregar: "
                        );

                        String valor = sc.nextLine().trim();

                        // Evitar cadenas vacías.
                        if (valor.isEmpty()) {

                            System.out.println(
                                "Error: el nombre no puede estar vacio."
                            );

                        } else {

                            ln.add(valor);

                            System.out.println(
                                "Elemento agregado correctamente."
                            );
                        }
                    }

                    break;

                // =====================================
                // ELIMINAR ELEMENTOS
                // =====================================

                case 2:

                    if (ln.isEmpty()) {

                        System.out.println(
                            "La lista esta vacia."
                        );

                    } else {

                        // Mostrar las posiciones disponibles.
                        System.out.println("\nElementos disponibles:");

                        for (int i = 0; i < ln.getSize(); i++) {

                            System.out.println(
                                (i + 1) + ". " + ln.getValueAt(i)
                            );
                        }

                        System.out.print(
                            "Ingrese la posicion que desea eliminar: "
                        );

                        try {

                            int eliminar = Integer.parseInt(
                                sc.nextLine().trim()
                            );

                            // Validar la posición introducida.
                            if (eliminar < 1 || eliminar > ln.getSize()) {

                                System.out.println(
                                    "Error: posicion incorrecta."
                                );

                            } else {

                                // Convertir la posición a índice.
                                ln.remove(eliminar - 1);

                                System.out.println(
                                    "Elemento eliminado correctamente."
                                );
                            }

                        } catch (NumberFormatException e) {

                            System.out.println(
                                "Error: ingrese una posicion valida."
                            );
                        }
                    }

                    break;

                // =====================================
                // ORDENAR ELEMENTOS
                // =====================================

                case 3:

                    if (ln.isEmpty()) {

                        System.out.println(
                            "La lista esta vacia."
                        );

                    } else {

                        // Ordenar los elementos alfabéticamente.
                        ln.sort();

                        System.out.println(
                            "Lista ordenada correctamente."
                        );

                        System.out.println(ln.getVectorText());
                    }

                    break;

                // =====================================
                // IMPRIMIR LISTA
                // =====================================

                case 4:

                    if (ln.isEmpty()) {

                        System.out.println(
                            "La lista esta vacia."
                        );

                    } else {

                        System.out.println("\n===== LISTA DE ELEMENTOS =====");

                        // Mostrar cada elemento con su posición.
                        for (int i = 0; i < ln.getSize(); i++) {

                            System.out.println(
                                (i + 1) + ". " + ln.getValueAt(i)
                            );
                        }

                        System.out.println(
                            "Total de elementos: " + ln.getSize()
                        );
                    }

                    break;

                // =====================================
                // BUSCAR ELEMENTOS
                // =====================================

                case 5:

                    if (ln.isEmpty()) {

                        System.out.println(
                            "La lista esta vacia."
                        );

                    } else {

                        System.out.print(
                            "Ingrese el nombre que desea buscar: "
                        );

                        String buscar = sc.nextLine().trim();

                        // Buscar el elemento dentro de la lista.
                        int posicion = ln.indexOf(buscar);

                        if (posicion != -1) {

                            System.out.println(
                                "Elemento encontrado en la posicion: "
                                + (posicion + 1)
                            );

                        } else {

                            System.out.println(
                                "El elemento no se encuentra en la lista."
                            );
                        }
                    }

                    break;

                // =====================================
                // SALIR
                // =====================================

                case 6:

                    System.out.println(
                        "Gracias por utilizar el programa."
                    );

                    break;

                default:

                    System.out.println(
                        "Error: opcion no valida."
                    );
            }

        } while (opcion != 6);

        // Cerrar Scanner.
        sc.close();
    }
}