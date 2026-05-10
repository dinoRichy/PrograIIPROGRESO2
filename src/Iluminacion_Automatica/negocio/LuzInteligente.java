package Iluminacion_Automatica.negocio;

public class LuzInteligente {

    private String idluz;
    private int nivelBrillo;
    private boolean encendida;

    public LuzInteligente(String idluz) {
        this.idluz = idluz;
    }

    public int getNivelBrillo() {
        return nivelBrillo;
    }

    public String getIdluz() {
        return this.idluz;
    }

    public boolean isEncendida() {
        return encendida;
    }

    public void setNivelBrillo(int nivel) {
        if (nivel > 0 && nivel <= 100) {
            this.nivelBrillo = nivel;
        }else  {
            System.out.println("Brillo fuera de rango (0-100)");
        }
    }

    public void encender() {
        this.encendida = true;
    }

    public void apagar() {
        this.encendida = false;
    }

    public void ajustarBrillo(int nivel) {
        if (this.encendida == true) {

            setNivelBrillo(nivel);
            System.out.println("Brillo ajustado a: "+ nivelBrillo);

        }else  {
            System.out.println("la luz esta apagada no se puede ajustar el brillo ");
        }
    }

    public void mostrarEstado() {
        if (this.encendida == true) {
            System.out.println("La luz " + idluz + " esta encendida con brillo: " + nivelBrillo);
        }else {
            System.out.println("la luz " + idluz +" esta apagada");
        }
    }

}
