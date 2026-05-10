package Iluminacion_Automatica.interfaz;

import Iluminacion_Automatica.negocio.LuzInteligente;

import java.util.Scanner;

public class MainPrograma {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LuzInteligente[] luz = new LuzInteligente[2];

       for(int i=0;i< luz.length;i++){
           System.out.println("ingrese el ID de la luz "+ (i+1));
           String idluz = sc.next();
           luz[i] = new LuzInteligente(idluz);
       }

       int opc;
       do{
           System.out.println("ingrese que opcion desea realizar");
           System.out.println("1. Prender Luz");
           System.out.println("2. Apagar Luz");
           System.out.println("3. Ajustar brillo");
           System.out.println("4. Salir");

           opc = sc.nextInt();

           switch(opc){
               case 1:
                   System.out.println("ingrese el ID de la luz");
                   String id = sc.next();

                   for( int i=0;i<luz.length;i++){
                       if (luz[i].getIdluz().equals(id)){
                           luz[i].encender();
                       }
                   }
                   break;

               case 2:
                   System.out.println("ingrese el ID de la luz");
                   id = sc.next();
                   for( int i=0;i<luz.length;i++){
                       if (luz[i].getIdluz().equals(id)){
                           luz[i].apagar();
                       }
                   }
                   break;

               case 3:
                   System.out.println("ingrese el ID de la luz");
                   id = sc.next();
                   System.out.println("ingrese el nivel de brillo");
                   int nivel = sc.nextInt();

                   for( int i=0;i<luz.length;i++){
                       if (luz[i].getIdluz().equals(id)){
                           luz[i].ajustarBrillo(nivel);
                       }
                   }
                   break;
           }

       } while (opc != 4);


        for (int i = 0; i < luz.length; i++) {
            luz[i].mostrarEstado();
        }

    }

}
