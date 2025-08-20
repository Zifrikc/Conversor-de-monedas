package org.example;

import org.example.Repository.ConsultaAPI;
import org.example.Repository.Moneda;

import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ConsultaAPI consulta = new ConsultaAPI();
        int opcion = 0;

        // Mensaje de bienvenida.
        System.out.println("**************************************************");
        System.out.println("¡Bienvenido/a al Conversor de Monedas!");
        System.out.println("Desarrollado para el reto de Alura Latam.");
        System.out.println("**************************************************");

        // Bucle principal que se ejecuta hasta que el usuario elija la opción de salir (7).
        while (opcion != 7) {
            // Muestra el menú de opciones.
            System.out.println("\nElija una opción de conversión:");
            System.out.println("1) Dólar Estadounidense (USD) =>> Peso Argentino (ARS)");
            System.out.println("2) Peso Argentino (ARS)       =>> Dólar Estadounidense (USD)");
            System.out.println("3) Dólar Estadounidense (USD) =>> Real Brasileño (BRL)");
            System.out.println("4) Real Brasileño (BRL)       =>> Dólar Estadounidense (USD)");
            System.out.println("5) Dólar Estadounidense (USD) =>> Peso Colombiano (COP)");
            System.out.println("6) Peso Colombiano (COP)      =>> Dólar Estadounidense (USD)");
            System.out.println("7) Salir");
            System.out.print("Opción: ");

            try {
                opcion = teclado.nextInt();

                // Procesa la opción solo si está en el rango válido para conversión.
                if (opcion >= 1 && opcion <= 6) {
                    System.out.print("Ingresa el valor que deseas convertir: ");
                    double cantidad = teclado.nextDouble();

                    String monedaOrigen = "";
                    String monedaDestino = "";

                    // Determina las monedas de origen y destino según la opción seleccionada.
                    switch (opcion) {
                        case 1: monedaOrigen = "USD"; monedaDestino = "ARS"; break;
                        case 2: monedaOrigen = "ARS"; monedaDestino = "USD"; break;
                        case 3: monedaOrigen = "USD"; monedaDestino = "BRL"; break;
                        case 4: monedaOrigen = "BRL"; monedaDestino = "USD"; break;
                        case 5: monedaOrigen = "USD"; monedaDestino = "COP"; break;
                        case 6: monedaOrigen = "COP"; monedaDestino = "USD"; break;
                    }

                    // Llama al método de la API para obtener el resultado de la conversión.
                    Moneda resultado = consulta.realizarConversion(monedaOrigen, monedaDestino, cantidad);

                    // Muestra el resultado formateado al usuario.
                    System.out.printf("\nEl valor de %.2f [%s] corresponde al valor final de %.2f [%s]\n",
                            cantidad, monedaOrigen, resultado.conversion_result(), monedaDestino);
                    System.out.println("--------------------------------------------------");

                } else if (opcion != 7) {
                    System.out.println("Opción no válida. Por favor, elige una opción del menú.");
                }

            } catch (InputMismatchException e) {
                System.out.println("\nError: Entrada no válida. Por favor, ingresa solo números.");
                teclado.next(); // Limpia el buffer del scanner para evitar un bucle infinito.
            } catch (RuntimeException e) {
                System.out.println("\nError: " + e.getMessage());
                System.out.println("La aplicación se cerrará.");
                opcion = 7; // Termina el bucle en caso de un error crítico.
            }
        }

        System.out.println("\nGracias por usar el Conversor de Monedas. ¡Hasta pronto!");
        teclado.close(); // Cierra el scanner para liberar recursos.
    }
}
