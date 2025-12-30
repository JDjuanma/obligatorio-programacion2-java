/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
 */
package Dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Empleado implements Serializable {

    private String nombre;
    private String cedula;
    private String celular;
    private int antiguedad;
    private double salarioMensual;
    private Area area;
    private Manager manager;
    private List<Movimiento> movimientos;

    //Constructor
    public Empleado(String unNombre, String unaCedula, String unCelular,
            int unaAntiguedad, double unSalarioMensual, Area unArea, Manager unManager) {

        // COMENTARIO: nombres de parámetros nemotécnicos
        this.nombre = unNombre;
        this.cedula = unaCedula;
        this.celular = unCelular;
        this.antiguedad = unaAntiguedad;
        this.salarioMensual = unSalarioMensual;
        this.area = unArea;
        this.manager = unManager;
        this.movimientos = new ArrayList<>();
    }

    //Getters
    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCelular() {
        return celular;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public Area getArea() {
        return area;
    }

    public Manager getManager() {
        return manager;
    }

    public List<Movimiento> getMovimientos() {
        return movimientos;
    }

    //Metodos logicos
    public double getCostoRestante(int mesActual) {
        double costo = 0;
        costo = salarioMensual * (12 - mesActual + 1);
        return costo;
    }
    
    public boolean tieneMovimientos() {
        boolean tiene = false;

        if (!movimientos.isEmpty()) {
            tiene = true;
        }

        return tiene;
    }

    //Metodos que modifican
    public void agregarMovimiento(Movimiento mov) {
        movimientos.add(mov);
    }

    //Setter exlusivos para Sistema
    void setArea(Area nuevaArea) {
        this.area = nuevaArea;
    }

    void setManager(Manager nuevoManager) {
        this.manager = nuevoManager;
    }

    //ToString
    @Override
    public String toString() {
        String texto = nombre + " - Cédula " + cedula;
        return texto;
    }
}
