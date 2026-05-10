package RegistroIP_verificacion.interfaz;

import RegistroIP_verificacion.negocio.RegistroIP;

public class MainPrograma {
    public static void main(String[] args) {

        RegistroIP[] registros = new RegistroIP[2];
        registros[0] = new RegistroIP("128.218.12.1", "10:00", true);
        registros[1] = new RegistroIP("344.323.432.42", "15:00", false);

        for (int i = 0; i < registros.length; i++) {
            registros[i].mostrarEstado();
        }

    }
}
