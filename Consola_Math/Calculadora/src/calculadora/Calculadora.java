/*
 * Descripción: Calculadora principal con menús interactivos.
 * Funcionalidades: Operaciones básicas, Fibonacci, factorial,
 * conversión de sistemas numéricos y unidades de longitud.
 *
 * Autora: Laura Lizbeth Sanchez Ramirez
 */

package calculadora;

import java.util.Scanner;

/**
 * Clase principal que gestiona los menús y las operaciones.
 */
public class Calculadora {

    // Scanner para leer datos desde la consola.
    static Scanner sc = new Scanner(System.in);

    /**
     * Inicia el programa y muestra el menú principal.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {

        char opcion = 0;

        // Mostrar el menú hasta seleccionar la opción F.
        do {
            System.out.println("\n===== CALCULADORA PRINCIPAL =====");
            System.out.println("A. Calculadora basica");
            System.out.println("B. Fibonacci");
            System.out.println("C. Factorial");
            System.out.println("D. Conversor de sistemas");
            System.out.println("E. Conversor de unidades");
            System.out.println("F. Salir");

            System.out.print("Seleccione una opcion: ");

            // Leer y normalizar la opción.
            String entrada = sc.nextLine().trim().toUpperCase();

            // Validar que se introduzca un solo carácter.
            if (entrada.length() != 1) {
                System.out.println("Opcion no valida.");
                continue;
            }

            opcion = entrada.charAt(0);

            // Ejecutar la funcionalidad seleccionada.
            switch (opcion) {

                case 'A':
                    menuCalculadoraBasica();
                    break;

                case 'B':
                    menuFibonacci();
                    break;

                case 'C':
                    menuFactorial();
                    break;

                case 'D':
                    menuConversorSistemas();
                    break;

                case 'E':
                    menuConversorUnidades();
                    break;

                case 'F':
                    System.out.println(
                        "Gracias por utilizar la calculadora."
                    );
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 'F');

        // Cerrar Scanner al finalizar.
        sc.close();
    }


    // =====================================
    // LECTURA Y VALIDACIÓN DE DATOS
    // =====================================

    /**
     * Solicita y valida un número entero.
     *
     * @param mensaje Mensaje mostrado al usuario.
     * @return Número entero válido.
     */
    public static int leerEntero(String mensaje) {

        // Repetir hasta recibir un entero válido.
        while (true) {
            try {
                System.out.print(mensaje);

                return Integer.parseInt(
                    sc.nextLine().trim()
                );

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: ingrese un numero entero valido."
                );
            }
        }
    }

    /**
     * Solicita y valida un número decimal finito.
     *
     * @param mensaje Mensaje mostrado al usuario.
     * @return Número decimal válido.
     */
    public static double leerDouble(String mensaje) {

        while (true) {
            try {
                System.out.print(mensaje);

                // Aceptar comas y puntos como separadores decimales.
                double numero = Double.parseDouble(
                    sc.nextLine().trim().replace(',', '.')
                );

                // Evitar valores infinitos y NaN.
                if (!Double.isFinite(numero)) {
                    throw new NumberFormatException();
                }

                return numero;

            } catch (NumberFormatException e) {
                System.out.println(
                    "Error: ingrese un numero valido."
                );
            }
        }
    }


    // =====================================
    // CALCULADORA BÁSICA
    // =====================================

    /**
     * Muestra el menú de operaciones aritméticas.
     * Permite sumar, restar, multiplicar y dividir.
     */
    public static void menuCalculadoraBasica() {

        // Crear objeto para realizar las operaciones.
        Calculadora_basica calculadora =
                new Calculadora_basica(0);

        int opcion;

        do {
            System.out.println("\n===== CALCULADORA BASICA =====");

            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.println("5. Regresar");

            opcion = leerEntero("Seleccione una opcion: ");

            // Solicitar operandos para las opciones 1 a 4.
            if (opcion >= 1 && opcion <= 4) {

                double num1 = leerDouble(
                    "Ingrese el primer numero: "
                );

                double num2 = leerDouble(
                    "Ingrese el segundo numero: "
                );

                double resultado;

                // Ejecutar la operación seleccionada.
                switch (opcion) {

                    case 1:
                        resultado = calculadora.sumar(num1, num2);

                        System.out.println(
                            "Resultado de la suma: " + resultado
                        );
                        break;

                    case 2:
                        resultado = calculadora.restar(num1, num2);

                        System.out.println(
                            "Resultado de la resta: " + resultado
                        );
                        break;

                    case 3:
                        resultado = calculadora.multi(num1, num2);

                        System.out.println(
                            "Resultado de la multiplicacion: "
                            + resultado
                        );
                        break;

                    case 4:

                        // Evitar divisiones entre cero.
                        if (num2 == 0) {
                            System.out.println(
                                "Error: no se puede dividir entre cero."
                            );
                        } else {
                            resultado = calculadora.div(num1, num2);

                            System.out.println(
                                "Resultado de la division: "
                                + resultado
                            );
                        }
                        break;
                }

            } else if (opcion != 5) {
                System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);
    }


    // =====================================
    // SUCESIÓN DE FIBONACCI
    // =====================================

    /**
     * Solicita una cantidad y muestra los términos de Fibonacci.
     * Permite generar entre 1 y 93 términos.
     */
    public static void menuFibonacci() {

        System.out.println("\n===== SUCESION FIBONACCI =====");

        int cantidad = leerEntero(
            "Ingrese la cantidad de terminos (1-93): "
        );

        // Validar la cantidad solicitada.
        if (cantidad < 1 || cantidad > 93) {
            System.out.println(
                "La cantidad debe estar entre 1 y 93."
            );
            return;
        }

        System.out.println("Sucesion Fibonacci:");

        // Calcular e imprimir los términos de la sucesión.
        for (int i = 0; i < cantidad; i++) {
            System.out.print(Fibonacci.fibo(i) + " ");
        }

        System.out.println();
    }


    // =====================================
    // FACTORIAL
    // =====================================

    /**
     * Solicita un número y calcula su factorial.
     * Admite valores enteros entre 0 y 170.
     */
    public static void menuFactorial() {

        System.out.println("\n===== FACTORIAL =====");

        int numero = leerEntero(
            "Ingrese un numero entero: "
        );

        // Rechazar números negativos.
        if (numero < 0) {
            System.out.println(
                "No existe factorial para numeros negativos."
            );
            return;
        }

        // Evitar superar el rango del tipo double.
        if (numero > 170) {
            System.out.println(
                "El numero es demasiado grande para el tipo double."
            );
            return;
        }

        // Calcular y mostrar el factorial.
        double resultado = Factorial.factorial(numero);

        System.out.println(
            "El factorial de " + numero + " es: " + resultado
        );
    }


    // =====================================
    // CONVERSOR DE SISTEMAS NUMÉRICOS
    // =====================================

    /**
     * Convierte números entre los sistemas binario,
     * octal, decimal y hexadecimal.
     */
    public static void menuConversorSistemas() {

        int opcion;

        do {
            System.out.println("\n===== CONVERSOR DE SISTEMAS =====");

            System.out.println("1. Binario a octal");
            System.out.println("2. Binario a decimal");
            System.out.println("3. Binario a hexadecimal");

            System.out.println("4. Octal a binario");
            System.out.println("5. Octal a decimal");
            System.out.println("6. Octal a hexadecimal");

            System.out.println("7. Decimal a binario");
            System.out.println("8. Decimal a octal");
            System.out.println("9. Decimal a hexadecimal");

            System.out.println("10. Hexadecimal a binario");
            System.out.println("11. Hexadecimal a octal");
            System.out.println("12. Hexadecimal a decimal");

            System.out.println("13. Regresar");

            opcion = leerEntero("Seleccione una opcion: ");

            // Regresar al menú principal.
            if (opcion == 13) {
                break;
            }

            // Validar el rango de opciones.
            if (opcion < 1 || opcion > 12) {
                System.out.println("Opcion no valida.");
                continue;
            }

            // Bases utilizadas para realizar la conversión.
            int baseOrigen;
            int baseDestino;

            // Asignar las bases según la opción seleccionada.
            switch (opcion) {

                case 1:
                    baseOrigen = 2;
                    baseDestino = 8;
                    break;

                case 2:
                    baseOrigen = 2;
                    baseDestino = 10;
                    break;

                case 3:
                    baseOrigen = 2;
                    baseDestino = 16;
                    break;

                case 4:
                    baseOrigen = 8;
                    baseDestino = 2;
                    break;

                case 5:
                    baseOrigen = 8;
                    baseDestino = 10;
                    break;

                case 6:
                    baseOrigen = 8;
                    baseDestino = 16;
                    break;

                case 7:
                    baseOrigen = 10;
                    baseDestino = 2;
                    break;

                case 8:
                    baseOrigen = 10;
                    baseDestino = 8;
                    break;

                case 9:
                    baseOrigen = 10;
                    baseDestino = 16;
                    break;

                case 10:
                    baseOrigen = 16;
                    baseDestino = 2;
                    break;

                case 11:
                    baseOrigen = 16;
                    baseDestino = 8;
                    break;

                case 12:
                    baseOrigen = 16;
                    baseDestino = 10;
                    break;

                default:
                    continue;
            }

            System.out.print("Ingrese el numero a convertir: ");

            // Leer el número como texto.
            String numero = sc.nextLine().trim().toUpperCase();

            try {

                // Convertir el número a la base seleccionada.
                String resultado =
                    Conversor_Sistemas.convertir(
                        numero,
                        baseOrigen,
                        baseDestino
                    );

                System.out.println(
                    "Resultado de la conversion: " + resultado
                );

            } catch (NumberFormatException e) {

                // Controlar números incompatibles con la base.
                System.out.println(
                    "Error: el numero no pertenece al sistema seleccionado."
                );
            }

        } while (opcion != 13);
    }


    // =====================================
    // CONVERSOR DE UNIDADES
    // =====================================

    /**
     * Convierte unidades de longitud entre el sistema
     * métrico y el imperial.
     */
    public static void menuConversorUnidades() {

        int opcion;

        do {
            System.out.println("\n===== CONVERSOR DE UNIDADES =====");

            System.out.println("1. Metros a yardas");
            System.out.println("2. Centimetros a pulgadas");
            System.out.println("3. Kilometros a millas");

            System.out.println("4. Yardas a metros");
            System.out.println("5. Pulgadas a centimetros");
            System.out.println("6. Millas a kilometros");

            System.out.println("7. Regresar");

            opcion = leerEntero("Seleccione una opcion: ");

            // Regresar al menú principal.
            if (opcion == 7) {
                break;
            }

            // Validar la opción seleccionada.
            if (opcion < 1 || opcion > 6) {
                System.out.println("Opcion no valida.");
                continue;
            }

            // Solicitar la cantidad que se desea convertir.
            double cantidad = leerDouble(
                "Ingrese la cantidad: "
            );

            double resultado;

            // Ejecutar y mostrar la conversión seleccionada.
            switch (opcion) {

                case 1:
                    resultado =
                        Conversor_Unidades.metrosYardas(cantidad);

                    System.out.println(
                        "Resultado: " + resultado + " yardas"
                    );
                    break;

                case 2:
                    resultado =
                        Conversor_Unidades.centimetrosPulgadas(cantidad);

                    System.out.println(
                        "Resultado: " + resultado + " pulgadas"
                    );
                    break;

                case 3:
                    resultado =
                        Conversor_Unidades.kmMillas(cantidad);

                    System.out.println(
                        "Resultado: " + resultado + " millas"
                    );
                    break;

                case 4:
                    resultado =
                        Conversor_Unidades.yardasMetros(cantidad);

                    System.out.println(
                        "Resultado: " + resultado + " metros"
                    );
                    break;

                case 5:
                    resultado =
                        Conversor_Unidades.pulgadasCentimetros(cantidad);

                    System.out.println(
                        "Resultado: " + resultado + " centimetros"
                    );
                    break;

                case 6:
                    resultado =
                        Conversor_Unidades.millasKm(cantidad);

                    System.out.println(
                        "Resultado: " + resultado + " kilometros"
                    );
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 7);
    }
}