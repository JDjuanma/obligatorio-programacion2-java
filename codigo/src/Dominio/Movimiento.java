/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
 */
package Dominio;

import java.io.Serializable;

public class Movimiento implements Serializable {

    private Area areaOrigen;
    private Area areaDestino;
    private int mes;

    //Constructor
    public Movimiento(Area areaOrigen, Area areaDestino, int mes) {
        this.areaOrigen = areaOrigen;
        this.areaDestino = areaDestino;
        this.mes = mes;
    }

    public Area getAreaOrigen() {
        return areaOrigen;
    }

    public Area getAreaDestino() {
        return areaDestino;
    }

    public int getMes() {
        return mes;
    }

    @Override
    public String toString() {
        String texto = "Mes " + mes + ": "
                + areaOrigen.getNombre() + " --> " + areaDestino.getNombre();
        return texto;
    }
}
