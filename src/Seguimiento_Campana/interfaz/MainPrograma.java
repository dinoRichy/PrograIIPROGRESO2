package Seguimiento_Campana.interfaz;

import Seguimiento_Campana.negocio.CampanaDigital;

import java.util.Scanner;

public class MainPrograma {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("cuantas campanas desea ingresar");
        int num = sc.nextInt();

        CampanaDigital[] campanas = new CampanaDigital[num];

        for(int i=0;i< campanas.length;i++){

            System.out.println("ingrese el nombre de la campana "+(i+1));
            String nombreCampana = sc.next();

            System.out.println("ingrese el numero de clics");
            int clics = sc.nextInt();

            System.out.println("ingrese el numero de conversiones");
            int conversiones = sc.nextInt();

            campanas[i] = new CampanaDigital(nombreCampana, clics, conversiones);
        }

        for(int i=0;i<num;i++){
            campanas[i].mostrarReporte();
        }

    }
}
