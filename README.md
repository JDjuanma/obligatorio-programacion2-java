# Obligatorio Programación 2 - Java (NetBeans)

**Universidad ORT Uruguay – Programación 2**

Este repositorio contiene el proyecto del obligatorio de Programación 2 desarrollado en Java utilizando NetBeans.  
El sistema modela la gestión de áreas, empleados y managers de una empresa, con una interfaz gráfica construida con Swing.

## 🚀 Tecnologías y herramientas

- Java SE
- NetBeans (proyecto estándar con `src`, `nbproject`, etc.)
- Swing para la interfaz gráfica
- Archivos de datos (`sistema.dat`) para persistencia sencilla

## 📂 Estructura principal

- `codigo/`  
  - `src/Dominio/` → clases de dominio (`Area`, `Empleado`, `Manager`, `Movimiento`, `Sistema`, etc.)  
  - `src/Interfaz/` → formularios y ventanas Swing (altas, modificaciones, reportes, ventana principal, etc.)  
  - `src/Recursos/` → imágenes usadas por la interfaz  
  - `sistema.dat` → datos del sistema  
  - `build.xml`, `manifest.mf` → archivos de construcción de NetBeans  
- `Documentacion/`  
  - PDF con el enunciado / documentación del obligatorio.

## ▶️ Cómo abrir y ejecutar el proyecto

1. Abrir **NetBeans**.
2. Ir a **File → Open Project...**
3. Seleccionar la carpeta `codigo/` de este repositorio.
4. Limpiar y compilar el proyecto.
5. Ejecutar la clase principal desde NetBeans (ventana principal del sistema).

> Nota: las carpetas `build/` y `dist/` se generan automáticamente al compilar; no es necesario versionarlas.

## 👤 Autor

Juan Manuel Díaz Yannone  
Universidad ORT Uruguay – Facultad de Ingeniería
