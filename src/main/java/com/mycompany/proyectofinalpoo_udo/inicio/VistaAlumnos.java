package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaAlumnos extends VistaModulo {
    public final JTextField txtMatricula;
    public final JTextField txtNombreAlumno;
    public final JTextField txtApellidoPaterno;
    public final JTextField txtApellidoMaterno;
    public final JComboBox<String> cmbCarrera;
    public final JComboBox<String> cmbSemestre;
    public final JComboBox<String> cmbGrupo;
    public final JButton btnFotografia;
    public final JCheckBox chkActivo;

    public VistaAlumnos() {
        super("Alumnos", "ID", "Matrícula", "Alumno", "Carrera", "Semestre", "Grupo", "Activo");
        txtMatricula = agregarCampo("Matrícula", texto("txtMatricula"));
        txtNombreAlumno = agregarCampo("Nombre(s)", texto("txtNombreAlumno"));
        txtApellidoPaterno = agregarCampo("Apellido paterno", texto("txtApellidoPaterno"));
        txtApellidoMaterno = agregarCampo("Apellido materno", texto("txtApellidoMaterno"));
        cmbCarrera = agregarCampo("Carrera", combo("cmbCarrera"));
        cmbSemestre = agregarCampo("Semestre", combo("cmbSemestre"));
        cmbGrupo = agregarCampo("Grupo", combo("cmbGrupo"));
        btnFotografia = agregarCampo("Fotografía", fotografia("btnFotografia"));
        chkActivo = agregarCampo("Activo", activo("chkActivo"));
    }
}
