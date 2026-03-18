package run;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        String contraseña;
        String msn = "";

        contraseña = JOptionPane.showInputDialog(null, "Ingrese su contraseña:");

        // Validación de campo vacio
        if (contraseña == null || contraseña.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar una contraseña");
            return; // detiene el programa aquí
        }

        //Cuenta cuantos caracteres tiene la contraseña
        int longitud = contraseña.length();


        //Variables de control para saber si hay numeros o mayusculas, empieza desde false
        boolean tieneNumero = false;
        boolean tieneMayuscula = false;

        // Recorre la contraseña, char c guarda cada caracter
        for (int i = 0; i < contraseña.length(); i++) {
            char c = contraseña.charAt(i);

            //Si encuentra un numero o una mayuscula cambia a true
            if (Character.isDigit(c)) {
                tieneNumero = true;
            }

            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            }
        }

        // Validaciones
        if (longitud < 8) {
            msn = "Tu contraseña es insegura";
        }
        else if (longitud >= 8 && tieneNumero && tieneMayuscula) {
            msn = "Tu contraseña es fuerte";
        }
        else if (longitud >= 8 && tieneNumero) {
            msn = "Tu contraseña es moderada";
        }
        else {
            msn = "Tu contraseña es insegura";
        }

        JOptionPane.showMessageDialog(null, msn);


    }
}
