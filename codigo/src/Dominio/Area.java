/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
 */
package Dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Area implements Serializable {

    private static final int MESES_EN_ANIO = 12;

    private String nombre;
    private String descripcion;
    private double presupuestoAnual;
    private double presupuestoDisponible;
    private List<Empleado> empleados;

    //Constructor
    public Area(String unNombre, String unaDescripcion, double unPresupuestoAnual) {
        this.nombre = unNombre;
        this.descripcion = unaDescripcion;
        this.presupuestoAnual = unPresupuestoAnual;
        this.presupuestoDisponible = unPresupuestoAnual;
        this.empleados = new ArrayList<>();
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String unaDescripcion) {
        descripcion = unaDescripcion;
    }

    public double getPresupuestoAnual() {
        return presupuestoAnual;
    }

    public double getPresupuestoDisponible() {
        return presupuestoDisponible;
    }

    public List<Empleado> getListaEmpleados() {

        return empleados;
    }

    //Metodos logicos
    public boolean tieneEmpleados() {
        boolean tiene = false;

        if (!empleados.isEmpty()) {
            tiene = true;
        }

        return tiene;
    }

    public double getPorcentajeAsignado() {
        double porcentaje = 0;

        if (presupuestoAnual != 0) {
            double asignado = presupuestoAnual - presupuestoDisponible;

            if (asignado < 0) {
                asignado = 0;
            }

            porcentaje = (asignado / presupuestoAnual) * 100;

            if (porcentaje < 0) {
                porcentaje = 0;
            }

            if (porcentaje > 100) {
                porcentaje = 100;
            }
        }

        return porcentaje;
    }

    public boolean puedeCubrirSalario(double salarioMensual, int mesActual) {
        boolean puedeCubrir = false;

        int mesesRestantes = MESES_EN_ANIO - mesActual + 1;
        double costo = salarioMensual * mesesRestantes;

        if (presupuestoDisponible >= costo) {
            puedeCubrir = true;
        }

        return puedeCubrir;
    }

    //Metodos que modifican
    public void descontarPresupuesto(double monto) {
        presupuestoDisponible = presupuestoDisponible - monto;

        if (presupuestoDisponible < 0) {
            presupuestoDisponible = 0;
        }
    }

    public void recuperarPresupuesto(double monto) {
    presupuestoDisponible = presupuestoDisponible + monto;

    if (presupuestoDisponible > presupuestoAnual) {
        presupuestoDisponible = presupuestoAnual;
    }
}

    //Manejo de Empleados
    public void agregarEmpleado(Empleado e) {
        if (!empleados.contains(e)) {
            empleados.add(e);
        }
    }

    public void quitarEmpleado(Empleado e) {
        empleados.remove(e);
    }

    //ToString
    @Override
    public String toString() {
        return nombre + " (" + String.format("%.0f", getPorcentajeAsignado()) + "% asignado)";
    }

}
