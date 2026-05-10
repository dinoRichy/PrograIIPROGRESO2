package Riesgo.negocio;

public class EvaluadorRiesgo {

    private int temperatura;
    private int ruido;
    private String riesgo;

    public EvaluadorRiesgo(int temperatura, int ruido, String riesgo) {
        this.temperatura = temperatura;
        this.ruido = ruido;
        this.riesgo = "";
    }

    public int getTemperatura() {
        return temperatura;
    }

    public int getRuido() {
        return ruido;
    }

    public String getRiesgo() {
        return riesgo;
    }

    public void setTemperatura(int temp) {


        if (temp >= 0 && temp <= 100) {
            this.temperatura = temp;
            calcularRiesgo();
        } else {
            System.out.println("Ingrese una temperatura entre 0 y 100");
        }

    }

    public void setRuido(int R) {
        if (R >= 0 && R <= 100) {
            this.ruido = R;
            calcularRiesgo();
        }else {
            System.out.println("Ingrese un ruido entre 0 y 100");
        }
    }

    public void calcularRiesgo(){
        
        if (this.ruido > 70 && this.temperatura > 70){
            riesgo = "ALTO";
            
        } else if (this.ruido > 70 || this.temperatura > 70 ) {
            riesgo = "medio";
            
        }else {
            riesgo = "bajo";
        }

    }

    public void mostrarResultado(){
        System.out.println("La temperatura es " + temperatura+ " y nivel de ruido "+ ruido);
        System.out.println("El nivel de riesgo es "+ riesgo);
    }

}
