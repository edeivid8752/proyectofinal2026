package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaAtencionesAlumnos extends VistaModulo {
    public final JComboBox<String> cmbAlumno;
    public final JComboBox<String> cmbPrefecto;
    public final JTextField txtFechaAtencion;
    public final JTextField txtNotas;

    public VistaAtencionesAlumnos() {
        super("Atenciones Alumnos", "ID", "Alumno", "Prefecto", "Fecha", "Notas");
        cmbAlumno = agregarCampo("Alumno", combo("cmbAlumno"));
        cmbPrefecto = agregarCampo("Prefecto", combo("cmbPrefecto"));
        txtFechaAtencion = agregarCampo("Fecha de atención", texto("txtFechaAtencion"));
        txtNotas = agregarCampo("Notas", texto("txtNotas"));
    }
}
