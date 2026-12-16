package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaAsistencias extends VistaModulo {
    public final JComboBox<String> cmbAlumno;
    public final JComboBox<String> cmbAsignacion;
    public final JTextField txtFecha;
    public final JComboBox<String> cmbEstado;
    public final JTextField txtHoraRegistro;
    public final JTextField txtObservaciones;

    public VistaAsistencias() {
        super("Asistencias", "ID", "Alumno", "Asignación", "Fecha", "Estado", "Hora");
        cmbAlumno = agregarCampo("Alumno", combo("cmbAlumno"));
        cmbAsignacion = agregarCampo("Asignación", combo("cmbAsignacion"));
        txtFecha = agregarCampo("Fecha", texto("txtFecha"));
        cmbEstado = agregarCampo("Estado", combo("cmbEstado", "asistencia", "falta", "justificante"));
        txtHoraRegistro = agregarCampo("Hora de registro", texto("txtHoraRegistro"));
        txtObservaciones = agregarCampo("Observaciones", texto("txtObservaciones"));
    }
}
