/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
 */
package Dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Manager implements Serializable {

    private String nombre;
    private String cedula;
    private String celular;
    private int antiguedad;
    private List<Empleado> empleadosACargo;

    //Constructor
    public Manager(String unNombre, String unaCedula, String unCelular, int unaAntiguedad) {
        
        this.nombre = unNombre;
        this.cedula = unaCedula;
        this.celular = unCelular;
        this.antiguedad = unaAntiguedad;
        this.empleadosACargo = new ArrayList<>();
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public List<Empleado> getEmpleadosACargo() {
        return empleadosACargo;
    }

    //Metodos logicos
    public int getCantidadEmpleadosACargo() {
        
        int cantidad = 0;
        cantidad = empleadosACargo.size();
        return cantidad;
    }

    //Metodos que modifican
    public void agregarEmpleado(Empleado e) {
        if (!empleadosACargo.contains(e)) {
            empleadosACargo.add(e);
        }
    }

    public void quitarEmpleado(Empleado e) {
        empleadosACargo.remove(e);
    }

    //ToString
    @Override
    public String toString() {
        String texto = nombre + " (" + antiguedad + " años, "
                + getCantidadEmpleadosACargo() + " empleados)";
        return texto;
    }
}
