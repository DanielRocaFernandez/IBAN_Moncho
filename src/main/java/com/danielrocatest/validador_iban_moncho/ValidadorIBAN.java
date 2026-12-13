package com.danielrocatest.validador_iban_moncho;

/**
 * Clase que comprueba si el IBAN es correcto.
 *
 * @author Daniel Roca Fernández
 */
public class ValidadorIBAN {

    /**
     * Crea un validador de IBAN.
     */
    public ValidadorIBAN() {
    }

    /**
     * Comprueba si un IBAN es correcto.
     *
     * @param iban el IBAN
     * @return true si es correcto y false si no
     */
    public boolean esValido(String iban) {
        // Quita los espacios y pasa todo a mayúscula
        iban = iban.replace(" ", "").toUpperCase();

        // TODOS los IBAN de España tienen 24 caracteres y empiezan por ES
        if (iban.length() != 24 || !iban.startsWith("ES")) {
            return false;
        }

        // Después del "ES" solo puede haber números
        for (int i = 2; i < iban.length(); i++) {
            if (!Character.isDigit(iban.charAt(i))) {
                return false;
            }
        }

        // Pasa los 4 primeros caracteres al final
        String reordenado = iban.substring(4) + iban.substring(0, 4);

        // Cambia las letras por números
        String numero = cambiarLetras(reordenado);

        // El IBAN es correcto si el resto de dividir entre 97 es 1 (así funciona)
        return calcularResto(numero) == 1;
    }

    /**
     * Cambia cada letra por su número (A = 10, B = 11 ... Z = 35).
     *
     * @param texto el texto con letras y números
     * @return el texto solo con números
     */
    public String cambiarLetras(String texto) {
        String resultado = "";
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isLetter(c)) {
                resultado = resultado + (c - 'A' + 10);
            } else {
                resultado = resultado + c;
            }
        }
        return resultado;
    }

    /**
     * Calcula el resto de dividir un número muy largo entre 97.
     *
     * @param numero el número escrito como texto
     * @return el resto de la división entre 97
     */
    public int calcularResto(String numero) {
        int resto = 0;
        // Vamoy cifra a cifra porque el número es demasiado largo para un long
        for (int i = 0; i < numero.length(); i++) {
            int cifra = numero.charAt(i) - '0';
            resto = (resto * 10 + cifra) % 97;
        }
        return resto;
    }
}
