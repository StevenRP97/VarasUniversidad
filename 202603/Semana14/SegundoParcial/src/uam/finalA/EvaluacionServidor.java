package uam.finalA;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class EvaluacionServidor {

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

        int[] peticionesServidor = new int[6];
        int sumaTotalPeticiones = 0;
        int conteoDiasSobrecarga = 0;

        System.out.println("=== MONITOREO DE TRÁFICO DE RED - SERVIDORES UAM ===");
        System.out.println("Cargando registro semanal de peticiones...");

        for (int i = 0; i < peticionesServidor.length; i++) {
            System.out.print("Digite la cantidad de peticiones del Día #" + (i + 1) + ": ");
            peticionesServidor[i] = entrada.nextInt();
        }

        System.out.println("\n=== DESPLIEGUE Y EVALUACIÓN DE SOBRECARGA ===");

        for (int i = 0; i < peticionesServidor.length; i++) {
            System.out.println("-> Registro Día #" + (i + 1) + " (Índice [" + i + "]) = " + peticionesServidor[i] + " peticiones.");
            sumaTotalPeticiones = sumaTotalPeticiones + peticionesServidor[i];

            if (peticionesServidor[i] > 500) {
                conteoDiasSobrecarga++;
            }
        }

        System.out.println("-> Carga total acumulada en la semana: " + sumaTotalPeticiones + " peticiones.");
        System.out.println("-> Cantidad de días con sobrecarga (> 500 peticiones): " + conteoDiasSobrecarga + " días.");
        System.out.println("=====================================================");

        entrada.close();
    }
}