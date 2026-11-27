package com.reto.app;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public final class Teclado {

    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Teclado() {
        // Clase de utilidades: no se crean objetos.
    }

    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Rango vacío: " + min + " > " + max);
        }
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(linea);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // Texto no numérico: se trata igual que un número fuera de rango.
            }
            System.out.println("Escribe un número entre " + min + " y " + max + ".");
        }
    }

    public static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    public static LocalDate leerFecha(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(sc.nextLine().trim(), FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no válida. Usa el formato dd/mm/aaaa, por ejemplo 27/11/2026.");
            }
        }
    }
}
