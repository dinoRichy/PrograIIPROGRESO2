package Seguimiento_Campana.negocio;

public class CampanaDigital {

    private String nombreCampana;
    private int clics;
    private int conversiones;

    public CampanaDigital(String nombreCampana, int clics, int conversiones) {
        this.nombreCampana = nombreCampana;
        this.clics = clics;
        this.conversiones = conversiones;
    }

    public String getNombreCampana() {
        return nombreCampana;
    }

    public int getClics() {
        return clics;
    }

    public int getConversiones() {
        return conversiones;
    }

    public void setNombreCampana(String nombreCampana) {
        this.nombreCampana = nombreCampana;
    }

    public void setClics(int clic) {
        if (clic == 0){
            System.out.println("ingrese un valor de clics diferente a 0");
        }else {
            this.clics = clic;
        }
    }

    public void setConversiones(int conv) {
        this.conversiones = conv;
    }

    public double tasaConversion(){
        if (clics == 0 && conversiones == 0){
            System.out.println("no se puede realizar la operacion ");
            return 0.0;
        }else {
            return (double) conversiones / clics *100;
        }
    }

    public void mostrarReporte(){
        System.out.println("la campana "+nombreCampana+ " tiene "+ clics + " clics y " + conversiones + " conversiones");
        System.out.printf("con una tasa de conversion de %.2f%%\n", tasaConversion());
    }

}
