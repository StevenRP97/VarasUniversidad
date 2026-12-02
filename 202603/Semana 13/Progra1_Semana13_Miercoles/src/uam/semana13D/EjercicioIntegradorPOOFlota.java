package uam.semana13D;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

public class EjercicioIntegradorPOOFlota {

    public static void main(String[] args) {
        // FORZAR SALIDA EN CONSOLA (Para las tildes y el colón)
        // Intentamos usar UTF-8 nativo en el flujo de impresión, si falla usamos Windows-1252
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            try {
                System.setOut(new PrintStream(System.out, true, "Windows-1252"));
            } catch (UnsupportedEncodingException ex) {
                System.err.println("Error configurando codificación: " + ex.getMessage());
            }
        }

        // Locale de Costa Rica/Español para garantizar coma decimal en printf (%,2f -> ,00) sin separador de miles
        Locale localeCR = Locale.forLanguageTag("es-CR");

        System.out.println("=== 1. CATÁLOGO POO Y POLIMORFISMO ===");
        VehiculoOperativo[] flota = new VehiculoOperativo[2];
        flota[0] = new CamionCarga("CAM-01", "Camión Cargo 8T", 320000.0, 8);
        flota[1] = new MotocicletaReparto("MOT-01", "Moto Urbana 250", 95000.0, 250);

        for (VehiculoOperativo v : flota) {
            System.out.println("Código: " + v.getCodigo() + " | Vehículo: " + v.getModelo());
            System.out.println("Costo Base: ₡" + v.getCostoBase());
            System.out.printf(localeCR, "Costo Operativo Final: ₡%.2f%n%n", v.calcularCostoOperativo());
        }

        System.out.println("=== 2. SEGUIMIENTO DE CONSUMO (MATRICES) ===");
        double[][] consumoTrimestral = {
            {18.0, 22.0, 20.0},
            {10.0, 14.0, 12.0}
        };

        System.out.println("--- Reporte Inicial de Consumo ---");
        imprimirConsumo(consumoTrimestral, localeCR);

        System.out.println("\n--- Prueba de Paso por Valor (Celda Individual) ---");
        System.out.println("Consumo en [0][0] previo en main: " + consumoTrimestral[0][0]);
        auditarConsumoPuntual(consumoTrimestral[0][0]);
        System.out.println("Consumo en [0][0] tras método: " + consumoTrimestral[0][0] + " (Sin cambios en main)");

        System.out.println("\n--- Ajuste de Consumo por Referencia (-2.0 unidades) ---");
        aplicarAjusteConsumo(consumoTrimestral, -2.0);
        imprimirConsumo(consumoTrimestral, localeCR);

        System.out.println("\n--- Copia Profunda de Matriz de Consumo ---");
        double[][] matrizClonada = clonarConsumo(consumoTrimestral);
        System.out.println("Matriz Clonada Resultante (Ubicación Independiente):");
        imprimirConsumo(matrizClonada, localeCR);

        System.out.println("\n=== 3. REQUERIMIENTO EXTRA: CÁLCULO DE COSTOS OPERATIVOS ===");
        calcularCostosTotales(flota, consumoTrimestral, localeCR);
    }

    public static void imprimirConsumo(double[][] datos, Locale locale) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                System.out.printf(locale, "%.1f u. ", datos[i][j]);
            }
            System.out.println();
        }
    }

    public static void auditarConsumoPuntual(double valor) {
        valor = 7777.0;
        System.out.println("  [Dentro de auditarConsumoPuntual] Valor local cambiado a: " + valor);
    }

    public static void aplicarAjusteConsumo(double[][] datos, double ajuste) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                datos[i][j] += ajuste;
            }
        }
    }

    public static double[][] clonarConsumo(double[][] origen) {
        double[][] copia = new double[origen.length][];
        for (int i = 0; i < origen.length; i++) {
            copia[i] = new double[origen[i].length];
            for (int j = 0; j < origen[i].length; j++) {
                copia[i][j] = origen[i][j];
            }
        }
        return copia;
    }

    public static void calcularCostosTotales(VehiculoOperativo[] flota, double[][] consumos, Locale locale) {
        double granTotal = 0.0;

        for (int i = 0; i < flota.length; i++) {
            double totalUnidades = 0.0;
            for (int j = 0; j < consumos[i].length; j++) {
                totalUnidades += consumos[i][j];
            }

            double costoUnitario = flota[i].calcularCostoOperativo();
            double costoTotalVehiculo = totalUnidades * costoUnitario;
            granTotal += costoTotalVehiculo;

            System.out.println("Vehículo: " + flota[i].getModelo() + " (" + flota[i].getCodigo() + ")");
            System.out.printf(locale, "  Total Unidades Consumidas: %.1f u.%n", totalUnidades);
            System.out.printf(locale, "  Costo Operativo Unitario (Polimórfico): ₡%.2f%n", costoUnitario);
            System.out.printf(locale, "  Costo Total del Vehículo: ₡%.2f%n%n", costoTotalVehiculo);
        }

        System.out.printf(locale, ">>> GRAN TOTAL DE COSTOS OPERATIVOS: ₡%.2f <<<%n", granTotal);
    }
}