package Riesgo.interfaz;

import Riesgo.negocio.EvaluadorRiesgo;

import java.util.Scanner;

public class MainPrograma {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Cuantas evaluaciones desea ingresar");
        int ev = sc.nextInt();

        EvaluadorRiesgo[] ries = new EvaluadorRiesgo[ev];


        for (int i=0;i<ries.length;i++){

            System.out.println("ingrese el nivel de temperatura para la evaluacion "+ (i+1));
            int temp = sc.nextInt();

            System.out.println("ingrese el nivel de ruido para la evaluacion " + (i+1));
            int R = sc.nextInt();

            String riesgo = "Aun sin calcular";

            ries[i] = new EvaluadorRiesgo(temp, R, riesgo);

            ries[i].setTemperatura(temp);
            ries[i].setRuido(R);
        }

        for (int i=0;i<ries.length;i++){
            System.out.println("para le evaluacion "+ (i+1));
            ries[i].mostrarResultado();
        }

    }
}
