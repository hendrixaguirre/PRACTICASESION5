package run;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el monto de su cuenta:");
        double monto = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Ingrese tipo de cliente (NORMAL, VIP, PREMIUM, EMPRESARIAL, GOLD, PLATINUM, ESTUDIANTE, FRECUENTE, NUEVO, ESPECIAL):");
        String tipoCliente = scanner.nextLine();


        tipoCliente = tipoCliente.toUpperCase();

        double descuento = 0;

        switch (tipoCliente) {
            case "NORMAL":
                descuento = monto * 0.05;
                break;
            case "VIP":
                descuento = monto * 0.10;
                break;
            case "PREMIUM":
                descuento = monto * 0.15;
                break;
            case "EMPRESARIAL":
                descuento = monto * 0.20;
                break;
            case "GOLD":
                descuento = monto * 0.25;
                break;
            case "PLATINUM":
                descuento = monto * 0.30;
                break;
            case "ESTUDIANTE":
                descuento = monto * 0.35;
                break;
            case "FRECUENTE":
                descuento = monto * 0.40;
                break;
            case "NUEVO":
                descuento = monto * 0.02;
                break;
            case "ESPECIAL":
                descuento = monto * 0.50;
                break;
            default:
                descuento = 0;
                System.out.println("Tipo de cliente no reconocido.");
                break;
        }

        double total = monto - descuento;

        System.out.println("El descuento es: " + descuento);
        System.out.println("Total a pagar: " + total);
    }
}

