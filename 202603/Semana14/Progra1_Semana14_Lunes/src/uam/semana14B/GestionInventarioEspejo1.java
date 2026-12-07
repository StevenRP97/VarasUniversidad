package uam.semana14B;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;

public class GestionInventarioEspejo1 {

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            try {
                System.setOut(new PrintStream(System.out, true, "Windows-1252"));
            } catch (UnsupportedEncodingException ex) {
                System.err.println("Error configurando codificación: " + ex.getMessage());
            }
        }

        // 1. Vector de Objetos Producto[] (Tamaño 3)
        Producto[] catalogo = new Producto[3];
        catalogo[0] = new Producto(501, "Laptop");
        catalogo[1] = new Producto(502, "Monitor");
        catalogo[2] = new Producto(503, "Teclado");

        // 2. Matriz de Objetos LoteInventario[][] (3 productos x 2 bodegas)
        LoteInventario[][] inventario = new LoteInventario[3][2];

        // Fila 0: Producto 501 (Laptop)
        inventario[0][0] = new LoteInventario("Bodega 1 Norte", 10);
        inventario[0][1] = new LoteInventario("Bodega 2 Sur", 5);

        // Fila 1: Producto 502 (Monitor)
        inventario[1][0] = new LoteInventario("Bodega 1 Norte", 20);
        inventario[1][1] = new LoteInventario("Bodega 2 Sur", 15);

        // Fila 2: Producto 503 (Teclado)
        inventario[2][0] = new LoteInventario("Bodega 1 Norte", 50);
        inventario[2][1] = new LoteInventario("Bodega 2 Sur", 30);

        System.out.println("=== 1. INVENTARIO ORIGINAL ===");
        imprimirInventario(catalogo, inventario);

        // 3. Copia Profunda de la Matriz de Objetos para Auditoría
        LoteInventario[][] inventarioAuditoria = clonarInventarioProfundo(inventario);

        // Modificación de prueba en el inventario original para demostrar aislamiento
        System.out.println("\n--- Actualizando stock original de Producto 501 en Bodega 1 Norte a 99 unidades ---");
        inventario[0][0].setCantidad(99);

        System.out.println("\n=== 2. INVENTARIO ORIGINAL ACTUALIZADO ===");
        imprimirInventario(catalogo, inventario);

        System.out.println("\n=== 3. MATRIZ COPIA DE AUDITORÍA (INTACTA) ===");
        imprimirInventario(catalogo, inventarioAuditoria);
    }

    public static void imprimirInventario(Producto[] productos, LoteInventario[][] lotes) {
        for (int i = 0; i < productos.length; i++) {
            System.out.println(productos[i].toString());
            for (int j = 0; j < lotes[i].length; j++) {
                System.out.println("   -> " + lotes[i][j].toString());
            }
        }
    }

    public static LoteInventario[][] clonarInventarioProfundo(LoteInventario[][] origen) {
        LoteInventario[][] copia = new LoteInventario[origen.length][];
        for (int i = 0; i < origen.length; i++) {
            copia[i] = new LoteInventario[origen[i].length];
            for (int j = 0; j < origen[i].length; j++) {
                if (origen[i][j] != null) {
                    copia[i][j] = new LoteInventario(
                            origen[i][j].getBodega(),
                            origen[i][j].getCantidad()
                    );
                }
            }
        }
        return copia;
    }
}
