package uam.semana14A;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class GestionAcademicaMaster {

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

        Scanner scanner = new Scanner(System.in);

        Estudiante[] estudiantes = new Estudiante[3];
        Evaluacion[][] evaluaciones = new Evaluacion[3][2];

        System.out.println("=== LECTURA Y ESCRITURA DE DATOS (VECTORES Y MATRICES DE OBJETOS) ===");

        // 1. Lectura de datos para el vector de Estudiantes y la matriz de Evaluaciones
        for (int i = 0; i < estudiantes.length; i++) {
            System.out.println("\n--- Registro del Estudiante #" + (i + 1) + " ---");
            System.out.print("Ingrese el ID: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer del salto de línea

            System.out.print("Ingrese el Nombre: ");
            String nombre = scanner.nextLine();

            estudiantes[i] = new Estudiante(id, nombre);

            for (int j = 0; j < evaluaciones[i].length; j++) {
                System.out.print("  Ingrese nombre de la Evaluación #" + (j + 1) + ": ");
                String materia = scanner.nextLine();

                System.out.print("  Ingrese la nota obtenida: ");
                double nota = scanner.nextDouble();
                scanner.nextLine(); // Limpiar buffer

                evaluaciones[i][j] = new Evaluacion(materia, nota);
            }
        }

        // 2. Despliegue de reporte consolidado
        System.out.println("\n=== REPORTE ACADÉMICO CONSOLIDADO ===");
        imprimirReporte(estudiantes, evaluaciones);

        // 3. Copia Profunda (Deep Copy) de la matriz de evaluaciones para respaldo/auditoría
        Evaluacion[][] respaldoEvaluaciones = clonarEvaluaciones(evaluaciones);

        // Demostración de independencia en memoria (modificando la nota [0][0] del original)
        System.out.println("\n--- Modificando nota [0][0] en matriz original a 100.0 (Prueba de aislamiento) ---");
        evaluaciones[0][0].setNota(100.0);

        System.out.println("\n=== REPORTE ORIGINAL ACTUALIZADO ===");
        imprimirReporte(estudiantes, evaluaciones);

        System.out.println("\n=== REPORTE RESPALDO CLONADO (INTACTO) ===");
        imprimirReporte(estudiantes, respaldoEvaluaciones);

        scanner.close();
    }

    public static void imprimirReporte(Estudiante[] estudiantes, Evaluacion[][] evaluaciones) {
        for (int i = 0; i < estudiantes.length; i++) {
            double sumaNotas = 0.0;
            System.out.println("\n" + estudiantes[i].toString());

            for (int j = 0; j < evaluaciones[i].length; j++) {
                System.out.println("   -> " + evaluaciones[i][j].toString());
                sumaNotas += evaluaciones[i][j].getNota();
            }

            double promedio = sumaNotas / evaluaciones[i].length;
            System.out.printf("   Promedio del estudiante: %.2f%n", promedio);
        }
    }

    public static Evaluacion[][] clonarEvaluaciones(Evaluacion[][] origen) {
        Evaluacion[][] copia = new Evaluacion[origen.length][];
        for (int i = 0; i < origen.length; i++) {
            copia[i] = new Evaluacion[origen[i].length];
            for (int j = 0; j < origen[i].length; j++) {
                if (origen[i][j] != null) {
                    copia[i][j] = new Evaluacion(
                            origen[i][j].getMateria(),
                            origen[i][j].getNota()
                    );
                }
            }
        }
        return copia;
    }
}