/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
 */
package Dominio;

public class ResultadoOperacion {

    private boolean ok;
    private String mensaje;

    public ResultadoOperacion(boolean ok, String mensaje) {
        this.ok = ok;
        this.mensaje = mensaje;
    }

    //Getters
    public boolean isOk() {
        return ok;
    }

    public String getMensaje() {
        return mensaje;
    }

    @Override
    public String toString() {
        return mensaje;
    }

}
