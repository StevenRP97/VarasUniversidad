package uam.finalB;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.Scanner;

public class EjercicioIntegradorPOOEnergia {

    private static final Locale LOCALE_SALIDA = Locale.forLanguageTag("es-CR");

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            try {
                System.setOut(new PrintStream(System.out, true, "Windows-1252"));
            } catch (UnsupportedEncodingException ex) {
                ex.printStackTrace();
            }
        }

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        System.out.println("=== 1. CAPTURA DE CATÁLOGO ENERGÉTICO Y POLIMORFISMO ===");

        System.out.print("Ingrese el código de la planta solar: ");
        String codSolar = entrada.nextLine();
        System.out.print("Ingrese el nombre de la planta solar: ");
        String nomSolar = entrada.nextLine();
        System.out.print("Ingrese la tarifa base de la planta solar: ");
        double tarifaSolar = entrada.nextDouble();
        System.out.print("Ingrese la cantidad de paneles activos: ");
        int paneles = entrada.nextInt();
        entrada.nextLine();

        System.out.print("Ingrese el código de la turbina eólica: ");
        String codEolica = entrada.nextLine();
        System.out.print("Ingrese el nombre de la turbina eólica: ");
        String nomEolica = entrada.nextLine();
        System.out.print("Ingrese la tarifa base de la turbina eólica: ");
        double tarifaEolica = entrada.nextDouble();
        System.out.print("Ingrese la velocidad promedio del viento (km/h): ");
        double viento = entrada.nextDouble();
        entrada.nextLine();

        UnidadGeneracion[] unidades = new UnidadGeneracion[2];
        unidades[0] = new PlantaSolar(codSolar, nomSolar, tarifaSolar, paneles);
        unidades[1] = new TurbinaEolica(codEolica, nomEolica, tarifaEolica, viento);

        System.out.println("\nResumen Polimórfico de Unidades");
        for (int i = 0; i < unidades.length; i++) {
            System.out.println("Código: " + unidades[i].getCodigo() + " | Unidad: " + unidades[i].getNombreUnidad());
            System.out.println("Tarifa Base: $" + unidades[i].getTarifaBase());
            System.out.printf(LOCALE_SALIDA, "Tarifa Efectiva: $%.2f%n", unidades[i].calcularTarifaEfectiva());
        }

        System.out.println("\n=== 2. SEGUIMIENTO DE PRODUCCIÓN (MATRICES) ===");

        double[][] produccion = new double[2][3];

        for (int i = 0; i < produccion.length; i++) {
            for (int j = 0; j < produccion[i].length; j++) {
                System.out.print("Ingrese producción de " + unidades[i].getNombreUnidad()
                        + " (" + unidades[i].getCodigo() + ") - Trimestre " + (j + 1) + " (MWh): ");
                produccion[i][j] = entrada.nextDouble();
            }
        }

        System.out.println("\nReporte Inicial de Producción");
        imprimirProduccion(produccion);

        System.out.println("\nPrueba de Paso por Valor (Celda Individual)");
        System.out.println("Producción en [0][0] previo en main: " + produccion[0][0]);
        auditarProduccionPuntual(produccion[0][0]);
        System.out.println("Producción en [0][0] tras método: " + produccion[0][0] + " (Sin cambios en main)");

        System.out.println("\nAjuste de Producción por Referencia (-1.5 MWh)");
        aplicarAjusteProduccion(produccion, 1.5);
        imprimirProduccion(produccion);

        System.out.println("\nCopia Profunda de Matriz de Producción");
        double[][] produccionClonada = clonarProduccion(produccion);
        System.out.println("Matriz Clonada Resultante (Ubicación Independiente):");
        imprimirProduccion(produccionClonada);

        System.out.println("\n=== 3. REQUERIMIENTO EXTRA: CÁLCULO DE INGRESOS OPERATIVOS ===");
        calcularIngresosTotales(unidades, produccion);

        entrada.close();
    }

    public static void imprimirProduccion(double[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf(LOCALE_SALIDA, "%.1f MWh\t", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public static void auditarProduccionPuntual(double valorCelda) {
        valorCelda = 9999.0;
        System.out.println("[Dentro de auditarProduccionPuntual] Valor local cambiado a: " + valorCelda);
    }

    public static void aplicarAjusteProduccion(double[][] matriz, double ajuste) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = matriz[i][j] - ajuste;
            }
        }
    }

    public static double[][] clonarProduccion(double[][] matrizOriginal) {
        double[][] copia = new double[matrizOriginal.length][matrizOriginal[0].length];
        for (int i = 0; i < matrizOriginal.length; i++) {
            for (int j = 0; j < matrizOriginal[i].length; j++) {
                copia[i][j] = matrizOriginal[i][j];
            }
        }
        return copia;
    }

    public static void calcularIngresosTotales(UnidadGeneracion[] unidades, double[][] matrizProduccion) {
        double granTotal = 0.0;

        for (int i = 0; i < unidades.length; i++) {
            double totalProduccionUnidad = 0.0;
            for (int j = 0; j < matrizProduccion[i].length; j++) {
                totalProduccionUnidad += matrizProduccion[i][j];
            }

            double tarifaEfectiva = unidades[i].calcularTarifaEfectiva();
            double ingresosUnidad = totalProduccionUnidad * tarifaEfectiva;
            granTotal += ingresosUnidad;

            System.out.println("Unidad: " + unidades[i].getNombreUnidad() + " (" + unidades[i].getCodigo() + ")");
            System.out.printf(LOCALE_SALIDA, "Total Producción: %.1f MWh%n", totalProduccionUnidad);
            System.out.printf(LOCALE_SALIDA, "Tarifa Efectiva Unitaria (Polimórfica): $%.2f%n", tarifaEfectiva);
            System.out.printf(LOCALE_SALIDA, "Ingresos Operativos de la Unidad: $%.2f%n", ingresosUnidad);
        }

        System.out.printf(LOCALE_SALIDA, ">>> GRAN TOTAL DE INGRESOS OPERATIVOS: $%.2f <<<%n", granTotal);
    }
}