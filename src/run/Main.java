package run;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        float peso;
        float distancia;
        String fragil;
        String msn = "";
        peso = Float.parseFloat(JOptionPane.showInputDialog(null, "Ingrese peso: "));
        distancia = Float.parseFloat(JOptionPane.showInputDialog(null, "Ingrese la distancia: "));
        fragil = JOptionPane.showInputDialog(null, "¿El producto es frágil? SI/ NO").toUpperCase();

        if(peso > 50 & distancia > 100){
            msn += "Se utilizará Transporte Pesado";
        }
        else {
            if(peso < 50 & distancia > 100 & fragil.equals("SI")){
                msn += "Se utilizará envío Premium";
            }
            else{
                if(peso < 10 & distancia < 20){
                    msn += "Se utilizará Dron";
                }
            }
        }
        JOptionPane.showMessageDialog(null, msn);
    }
}
