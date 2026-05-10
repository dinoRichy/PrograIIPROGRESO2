package RegistroIP_verificacion.negocio;

public class RegistroIP {
    private String direccionIp;
    private String horaAcceso;
    private boolean permitida;

    public RegistroIP(String direccionIp, String horaAcceso, boolean permitida) {
        this.direccionIp = direccionIp;
        this.horaAcceso = horaAcceso;
        this.permitida = permitida;
    }

    public String getDireccionIp() {
        return direccionIp;
    }

    public String getHoraAcceso() {
        return horaAcceso;
    }

    public boolean isPermitida() {
        return permitida;
    }

    public void setDireccionIp(String direccionIp) {
        this.direccionIp = direccionIp;
    }

    public void setPermitida(boolean permitida) {
        this.permitida = permitida;
    }

    public void mostrarEstado(){
        if (this.permitida == true){
            System.out.println("La ip "+ direccionIp + " con hora de acceso: "+ horaAcceso +  " Tiene acceso ");
        }else {
            System.out.println("La ip "+ direccionIp + " con hora de acceso: "+ horaAcceso + " No tiene acceso ");
        }
    }

}
