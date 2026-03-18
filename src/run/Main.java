package run;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        int dia, mes, anio;
        boolean fechaValida = true;

        dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el día:"));
        mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes:"));
        anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el año:"));

        if (anio <= 0) {
            fechaValida = false;
        }

        switch (mes) {

            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                if (dia < 1 || dia > 31) {
                    fechaValida = false;
                }
                break;


            case 4: case 6: case 9: case 11:
                if (dia < 1 || dia > 30) {
                    fechaValida = false;
                }
                break;


            case 2:
                boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);

                if (bisiesto) {
                    if (dia < 1 || dia > 29) {
                        fechaValida = false;
                    }
                } else {
                    if (dia < 1 || dia > 28) {
                        fechaValida = false;
                    }
                }
                break;

            default:
                fechaValida = false;
        }

        if (fechaValida) {
            JOptionPane.showMessageDialog(null, "La fecha es válida");
        } else {
            JOptionPane.showMessageDialog(null, "La fecha NO es válida ");
        }
    }
}