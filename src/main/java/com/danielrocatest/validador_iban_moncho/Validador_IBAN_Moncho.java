package com.danielrocatest.validador_iban_moncho;

import java.util.Scanner;

/**
 * Clase principal. Pide un IBAN al usuario y le dice si es correcto.
 *
 * @author Daniel Roca Fernández
 */
public class Validador_IBAN_Moncho {

    /**
     * Crea la clase principal.
     */
    public Validador_IBAN_Moncho() {
    }

    /**
     * Método principal del programa.
     *
     * @param args ni se usan
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ValidadorIBAN validador = new ValidadorIBAN();
        String respuesta;

        do {
            System.out.print("Introduce un IBAN: ");
            String iban = teclado.nextLine();

            if (validador.esValido(iban)) {
                System.out.println("El IBAN es correcto.");
            } else {
                System.out.println("El IBAN no es correcto.");
            }

            System.out.print("Quieres validar otro IBAN? (s/n): ");
            respuesta = teclado.nextLine();
        } while (respuesta.equalsIgnoreCase("s"));

        System.out.println("Programa terminado.");
    }
}
