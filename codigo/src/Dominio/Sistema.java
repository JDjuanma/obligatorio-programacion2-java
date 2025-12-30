/*
Juan Manuel Diaz - 327538
Franco Diaz  - 357834
 */
package Dominio;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

public class Sistema extends Observable implements Serializable {

    private List<Area> areas;
    private List<Manager> managers;
    private List<Empleado> empleados;

    //Constructor
    public Sistema() {
        this.areas = new ArrayList<>();
        this.managers = new ArrayList<>();
        this.empleados = new ArrayList<>();

    }

    public List<Area> getAreas() {
        return areas;
    }

    public List<Manager> getManagers() {
        return managers;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    private Area buscarArea(String nombre) {
        Area encontrada = null;
        boolean encontre = false;

        int i = 0;
        while (i < areas.size() && !encontre) {
            Area unaArea = areas.get(i);
            if (unaArea.getNombre().equalsIgnoreCase(nombre)) {
                encontrada = unaArea;
                encontre = true;
            }
            i = i + 1;
        }

        return encontrada;
    }

    private Manager buscarManager(String cedula) {
        Manager encontrado = null;
        boolean encontre = false;

        int i = 0;
        while (i < managers.size() && !encontre) {
            Manager unManager = managers.get(i);
            if (unManager.getCedula().equalsIgnoreCase(cedula)) {
                encontrado = unManager;
                encontre = true;
            }
            i = i + 1;
        }

        return encontrado;
    }

    private Empleado buscarEmpleado(String cedula) {
        Empleado encontrado = null;
        boolean encontre = false;

        int i = 0;
        while (i < empleados.size() && !encontre) {
            Empleado unEmpleado = empleados.get(i);
            if (unEmpleado.getCedula().equalsIgnoreCase(cedula)) {
                encontrado = unEmpleado;
                encontre = true;
            }
            i = i + 1;
        }

        return encontrado;
    }

    public ResultadoOperacion altaArea(String nombre, String descripcion, double presupuestoAnual) {
        boolean ok = true;
        String mensaje = "Área registrada correctamente.";

        Area existe = buscarArea(nombre);

        if (existe != null) {
            ok = false;
            mensaje = "Error: ya existe un área con ese nombre.";
        } else {
            Area nueva = new Area(nombre, descripcion, presupuestoAnual);
            areas.add(nueva);

            setChanged();
            notifyObservers();
        }

        return new ResultadoOperacion(ok, mensaje);
    }

    public ResultadoOperacion bajaArea(String nombre) {

        boolean ok = true;
        String mensaje = "Área eliminada correctamente.";

        Area areaEncontrada = buscarArea(nombre);

        if (areaEncontrada == null) {
            ok = false;
            mensaje = "Error: no existe un área con ese nombre.";
        } else {
            if (areaEncontrada.tieneEmpleados()) {
                ok = false;
                mensaje = "Error: no se puede eliminar el área ya que tiene empleados.";
            } else {
                areas.remove(areaEncontrada);

                setChanged();
                notifyObservers();
            }
        }
        return new ResultadoOperacion(ok, mensaje);
    }

    public ResultadoOperacion altaManager(String nombre, String cedula, String celular, int antiguedad) {
        String mensaje = "Manager registrado correctamente";
        boolean ok = true;

        Manager mExiste = buscarManager(cedula);
        Empleado eExiste = buscarEmpleado(cedula);

        if (mExiste != null || eExiste != null) {
            ok = false;
            mensaje = "Error: Ya existe un usuario con esa cédula.";
        } else {
            Manager nuevo = new Manager(nombre, cedula, celular, antiguedad);
            managers.add(nuevo);

            setChanged();
            notifyObservers();
        }
        return new ResultadoOperacion(ok, mensaje);
    }

    public ResultadoOperacion bajaManager(String cedula) {
        String mensaje = "Manager eliminado correctamente.";
        boolean ok = true;

        Manager encontrado = buscarManager(cedula);

        if (encontrado == null) {
            ok = false;
            mensaje = "Error: No existe un manager con esa cédula.";
        } else {
            if (encontrado.getCantidadEmpleadosACargo() > 0) {
                ok = false;
                mensaje = "Error: No se puede eliminar el manager ya que tiene empleados a su cargo.";
            } else {
                managers.remove(encontrado);

                setChanged();
                notifyObservers();
            }
        }
        return new ResultadoOperacion(ok, mensaje);
    }

    public ResultadoOperacion altaEmpleado(String nombre, String cedula, String celular,
            int antiguedad, double salarioMensual, String textoCV,
            Manager manager, Area area) {

        String mensaje = "Empleado registrado correctamente.";
        boolean ok = true;

        Manager eManager = buscarManager(cedula);
        Empleado eEmpleado = buscarEmpleado(cedula);

        if (eManager != null || eEmpleado != null) {
            ok = false;
            mensaje = "Error: Existe un usuario con esa cédula.";
        }

        double costoAnual = salarioMensual * 12;

        if (ok) {
            if (area.getPresupuestoDisponible() < costoAnual) {
                ok = false;
                mensaje = "Error: el área no tiene presupuesto suficiente.";
            }
        }

        if (ok) {
            try {
                java.io.File carpeta = new java.io.File("cvs");
                if (!carpeta.exists()) {
                    carpeta.mkdir();
                }

                String archivoNombre = "CV" + cedula.replace(".", "").replace("-", "") + ".txt";
                java.io.PrintWriter pw = new java.io.PrintWriter(new java.io.File(carpeta, archivoNombre));

                pw.println(textoCV);

                if (pw.checkError()) {
                    ok = false;
                    mensaje = "Error al escribir el archivo de CV.";
                }

                pw.close();

            } catch (java.io.FileNotFoundException ex) {
                ok = false;
                mensaje = "Error: no se pudo crear el archivo de CV.";
            }

        }
        if (ok) {
            Empleado nuevo = new Empleado(nombre, cedula, celular, antiguedad,
                    salarioMensual, area, manager);
            empleados.add(nuevo);
            area.agregarEmpleado(nuevo);
            manager.agregarEmpleado(nuevo);
            area.descontarPresupuesto(costoAnual);

            setChanged();
            notifyObservers();
        }
        return new ResultadoOperacion(ok, mensaje);

    }

    public ResultadoOperacion moverEmpleado(String cedulaEmpleado, Area nuevaArea, int mes) {

        boolean ok = true;
        String mensaje = "Empleado movido correctamente.";

        Empleado emp = buscarEmpleado(cedulaEmpleado);

        if (emp == null) {
            ok = false;
            mensaje = "Error: No existe un empleado con esa cédula.";
        } else {

            Area areaOrigen = emp.getArea();

            if (areaOrigen.equals(nuevaArea)) {
                ok = false;
                mensaje = "Error: El empleado ya se encuentra en esa área.";
            } else {

                double costo = emp.getCostoRestante(mes);

                if (!nuevaArea.puedeCubrirSalario(emp.getSalarioMensual(), mes)) {
                    ok = false;
                    mensaje = "Error: El área destino no tiene presupuesto suficiente.";
                } else {

                    areaOrigen.recuperarPresupuesto(costo);
                    nuevaArea.descontarPresupuesto(costo);

                    areaOrigen.quitarEmpleado(emp);
                    nuevaArea.agregarEmpleado(emp);

                    emp.setArea(nuevaArea);

                    Movimiento mov = new Movimiento(areaOrigen, nuevaArea, mes);
                    emp.agregarMovimiento(mov);

                    setChanged();
                    notifyObservers();
                }
            }
        }

        return new ResultadoOperacion(ok, mensaje);
    }

    public List<Movimiento> getTodosLosMovimientos() {
        List<Movimiento> lista = new ArrayList<Movimiento>();

        for (int i = 0; i < empleados.size(); i = i + 1) {
            Empleado e = empleados.get(i);

            List<Movimiento> listaMovs = e.getMovimientos();

            for (int j = 0; j < listaMovs.size(); j = j + 1) {
                lista.add(listaMovs.get(j));
            }
        }

        return lista;
    }

    //Persistencia
    public void guardarSistema() {
        try {
            java.io.FileOutputStream fos = new java.io.FileOutputStream("sistema.dat");
            java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(fos);

            oos.writeObject(this);

            oos.close();
            fos.close();

        } catch (java.io.FileNotFoundException ex) {
            System.out.println("Error: no se pudo crear el archivo del sistema.");
        } catch (java.io.IOException ex) {
            System.out.println("Error: problema al guardar los datos del sistema.");
        }
    }

    public static Sistema cargarSistema() {
        Sistema sis = null;

        try {
            java.io.FileInputStream fis = new java.io.FileInputStream("sistema.dat");
            java.io.ObjectInputStream ois = new java.io.ObjectInputStream(fis);

            sis = (Sistema) ois.readObject();

            ois.close();
            fis.close();

        } catch (java.io.FileNotFoundException ex) {
            sis = new Sistema();
        } catch (java.io.IOException ex) {
            sis = new Sistema();
        } catch (ClassNotFoundException ex) {
            sis = new Sistema();
        }
        return sis;
    }

    public List<Empleado> getEmpleadosOrdenadosPorSalario() {

        List<Empleado> copia = new ArrayList<>(empleados);

        java.util.Collections.sort(copia, new java.util.Comparator<Empleado>() {
            @Override
            public int compare(Empleado a, Empleado b) {
                return Double.compare(a.getSalarioMensual(), b.getSalarioMensual());
            }
        });

        return copia;
    }

    public List<Area> getAreasOrdenadasPorNombre() {
        List<Area> copia = new ArrayList<>(areas);

        java.util.Collections.sort(copia, new java.util.Comparator<Area>() {
            @Override
            public int compare(Area a1, Area a2) {
                return a1.getNombre().compareToIgnoreCase(a2.getNombre());
            }
        });
        return copia;
    }

    public List<Area> getAreasOrdenadasPorPorcentaje() {
        List<Area> copia = new ArrayList<>(areas);

        java.util.Collections.sort(copia, new java.util.Comparator<Area>() {
            @Override
            public int compare(Area a1, Area a2) {
                double p1 = a1.getPorcentajeAsignado();
                double p2 = a2.getPorcentajeAsignado();

                if (p1 > p2) {
                    return -1;
                }
                if (p1 < p2) {
                    return 1;
                }
                return 0;
            }
        });

        return copia;
    }

    public List<Manager> getManagersOrdenadosPorAntiguedad() {
        List<Manager> copia = new ArrayList<>(managers);

        java.util.Collections.sort(copia, new java.util.Comparator<Manager>() {
            @Override
            public int compare(Manager m1, Manager m2) {
                return Integer.compare(m2.getAntiguedad(), m1.getAntiguedad());
            }
        });
        return copia;
    }

    public ResultadoOperacion modificarAreaDescripcion(String nombreArea, String nuevaDescripcion) {
        String mensaje = "Área modificada correctamente.";
        boolean ok = true;

        Area encontrada = buscarArea(nombreArea);

        if (encontrada == null) {
            ok = false;
            mensaje = "Error: No existe un área con ese nombre.";
        } else {
            encontrada.setDescripcion(nuevaDescripcion);

            setChanged();
            notifyObservers();
        }
        return new ResultadoOperacion(ok, mensaje);

    }

    public ResultadoOperacion modificarManagerCelular(String cedula, String nuevoCelular) {
        String mensaje = "Celular de manager modificado correctamente.";
        boolean ok = true;

        Manager encontrado = buscarManager(cedula);

        if (encontrado == null) {
            ok = false;
            mensaje = "Error: No existe un manager con esa cédula.";
        } else {
            encontrado.setCelular(nuevoCelular);

            setChanged();
            notifyObservers();
        }
        return new ResultadoOperacion(ok, mensaje);

    }

    private String cargarCVDesdeArchivo(String cedula) {
        String resultado = "";

        String ced = cedula.replace(".", "").replace("-", "");
        String ruta = "cvs/CV" + ced + ".txt";

        try {
            BufferedReader br = new BufferedReader(new FileReader(ruta));

            StringBuilder sb = new StringBuilder();
            String linea = br.readLine();

            while (linea != null) {
                sb.append(linea).append("\n");
                linea = br.readLine();
            }

            br.close();
            resultado = sb.toString();

        } catch (java.io.FileNotFoundException ex) {
            resultado = "CV no disponible.";
        } catch (java.io.IOException ex) {
            resultado = "Error leyendo el archivo de CV.";
        }

        return resultado;
    }

    public String reporteInteligente(Area origen, Empleado emp, Area destino) {

        String resultado = "";
        String apiKey = System.getenv("ERP_API_KEY");

        if (apiKey == null || apiKey.trim().isEmpty()) {
            resultado = "ERROR: No se encontró la variable de entorno ERP_API_KEY.";
        } else {
            String cvTexto = cargarCVDesdeArchivo(emp.getCedula());
            String prompt
                    = "Evaluar brevemente el movimiento del empleado.\n\n"
                    + "Empleado: " + emp.getNombre() + " (CI " + emp.getCedula() + ")\n"
                    + "Origen: " + origen.getNombre() + "\n"
                    + "Destino: " + destino.getNombre() + "\n\n"
                    + "Currículum:\n" + cvTexto + "\n\n"
                    + "Por favor, responder SOLO lo siguiente:\n"
                    + "1) 1 ventaja del movimiento\n"
                    + "2) 1 desventaja del movimiento\n"
                    + "3) 1 conclusión corta.\n\n"
                    + "IMPORTANTE: No usar Markdown, no usar negritas, no usar **, no usar viñetas especiales.\n"
                    + "Formato simple y texto plano.";

            try {
                JsonObject jsonRoot = new JsonObject();
                JsonArray jsonContents = new JsonArray();
                JsonObject jsonContent = new JsonObject();
                JsonArray jsonParts = new JsonArray();
                JsonObject jsonPart = new JsonObject();

                jsonPart.addProperty("text", prompt);
                jsonParts.add(jsonPart);

                jsonContent.addProperty("role", "user");
                jsonContent.add("parts", jsonParts);
                jsonContents.add(jsonContent);
                jsonRoot.add("contents", jsonContents);

                URL url = new URL(
                        "https://generativelanguage.googleapis.com/v1beta/models/"
                        + "gemini-2.5-flash:generateContent?key=" + apiKey
                );

                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setConnectTimeout(15000);
                con.setReadTimeout(20000);
                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                con.setDoOutput(true);

                OutputStreamWriter wr = new OutputStreamWriter(con.getOutputStream(), "UTF-8");
                wr.write(jsonRoot.toString());
                wr.flush();
                wr.close();

                BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
                StringBuilder sb = new StringBuilder();

                String linea = br.readLine();
                while (linea != null) {
                    sb.append(linea);
                    linea = br.readLine();
                }
                br.close();
                JsonObject resp = JsonParser.parseString(sb.toString()).getAsJsonObject();

                JsonArray candidates = resp.getAsJsonArray("candidates");
                JsonObject firstCandidate = candidates.get(0).getAsJsonObject();
                JsonObject contentObj = firstCandidate.getAsJsonObject("content");
                JsonArray partsArr = contentObj.get("parts").getAsJsonArray();

                String texto = partsArr.get(0).getAsJsonObject().get("text").getAsString();

                resultado = texto;

            } catch (java.io.FileNotFoundException ex) {
                resultado = "Error: la API no devolvió una respuesta válida.";
            } catch (java.io.IOException ex) {
                resultado = "Error de comunicación con la API de Google.";
            }
        }

        return resultado;
    }

    public void cargarDatosDePrueba() {

        altaArea("Personal",
                "Reclutamiento de personal, promociones, gestión de cargos",
                100000);

        altaArea("RRHH",
                "Relacionamiento en la empresa, organigrama, gestión de equipos",
                80000);

        altaArea("Seguridad",
                "Seguridad física, vigilancia, seguridad informática, protocolos y políticas de seguridad",
                120000);

        altaArea("Comunicaciones",
                "Comunicaciones internas, reglas y protocolos, comunicaciones con proveedores y clientes",
                20000);

        altaArea("Marketing",
                "Acciones planificadas, publicidad en medios masivos, publicidad en redes, gestión de redes",
                95000);

        altaManager("Ana Martínez", "4.568.369-1", "099 123456", 10);
        altaManager("Ricardo Morales", "3.214.589-3", "094 121212", 4);
        altaManager("Laura Torales", "3.589.257-5", "099 654321", 1);
        altaManager("Juan Pablo Zapata", "4.555.197-7", "099 202020", 5);
    }

}
