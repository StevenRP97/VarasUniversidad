package uam.semana13C;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class EjercicioIntegradorPOOMatrices {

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

        System.out.println("=== 1. CATÁLOGO POO Y POLIMORFISMO ===");
        Laptop laptopPro = new Laptop("LAP-01", "Laptop Gamer", 450000.0, 16);
        Telefono telefonoPro = new Telefono("TEL-01", "Smartphone Gama Alta", 280000.0, 256);

        ProductoTech[] catalogo = {laptopPro, telefonoPro};

        for (ProductoTech prod : catalogo) {
            System.out.printf("Código: %s | Descripción: %s | Precio Base: ₡%,.2f | Precio Venta: ₡%,.2f%n",
                    prod.getCodigo(),
                    prod.getDescripcion(),
                    prod.getPrecioBase(),
                    prod.calcularPrecioVenta());
        }

        System.out.println("\n=== 2. MATRIZ DE VENTAS MENSUALES (2x3) ===");
        // 2 productos (filas) x 3 meses (columnas)
        double[][] ventasMensuales = {
            {15.0, 22.0, 18.0},
            {40.0, 35.0, 50.0}
        };

        System.out.println("Ventas originales:");
        imprimirVentas(ventasMensuales);

        System.out.println("\n--- Prueba de Paso por Valor ---");
        System.out.println("Valor antes de auditar [0][0]: " + ventasMensuales[0][0]);
        auditarVentaPuntual(ventasMensuales[0][0]);
        System.out.println("Valor después de auditar [0][0] (sin cambios en original): " + ventasMensuales[0][0]);

        System.out.println("\n--- Copia Profunda (Deep Copy) antes de aplicar rebaja ---");
        double[][] respaldoVentas = clonarVentas(ventasMensuales);

        System.out.println("\n--- Prueba de Paso por Referencia (Aplicando rebaja de 2.0 unidades) ---");
        aplicarDescuentoVentas(ventasMensuales, 2.0);
        System.out.println("Matriz original modificada:");
        imprimirVentas(ventasMensuales);

        System.out.println("\nMatriz clonada (intacta gracias al Deep Copy):");
        imprimirVentas(respaldoVentas);
    }

    public static void imprimirVentas(double[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            System.out.print("Producto " + (i + 1) + ": ");
            for (int j = 0; j < datos[i].length; j++) {
                System.out.printf("[Mes %d: %.1f] ", (j + 1), datos[i][j]);
            }
            System.out.println();
        }
    }

    public static void auditarVentaPuntual(double venta) {
        venta = 8888.0;
        System.out.println("Valor modificado localmente dentro del método: " + venta);
    }

    public static void aplicarDescuentoVentas(double[][] datos, double rebaja) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                datos[i][j] -= rebaja;
            }
        }
    }

    public static double[][] clonarVentas(double[][] origen) {
        double[][] copia = new double[origen.length][];
        for (int i = 0; i < origen.length; i++) {
            copia[i] = new double[origen[i].length];
            for (int j = 0; j < origen[i].length; j++) {
                copia[i][j] = origen[i][j];
            }
        }
        return copia;
    }
}