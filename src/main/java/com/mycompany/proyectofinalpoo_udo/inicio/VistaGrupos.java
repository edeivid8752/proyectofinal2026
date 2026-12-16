package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaGrupos extends VistaModulo {
    public final JComboBox<String> cmbCarrera;
    public final JComboBox<String> cmbSemestre;
    public final JTextField txtNombreGrupo;
    public final JComboBox<String> cmbTurno;
    public final JComboBox<String> cmbPeriodo;
    public final JTextField txtAnio;
    public final JCheckBox chkActivo;

    public VistaGrupos() {
        super("Grupos", "ID", "Grupo", "Carrera", "Semestre", "Turno", "Periodo", "Año");
        cmbCarrera = agregarCampo("Carrera", combo("cmbCarrera"));
        cmbSemestre = agregarCampo("Semestre", combo("cmbSemestre"));
        txtNombreGrupo = agregarCampo("Nombre del grupo", texto("txtNombreGrupo"));
        cmbTurno = agregarCampo("Turno", combo("cmbTurno", "Matutino"));
        cmbPeriodo = agregarCampo("Periodo", combo("cmbPeriodo", "Enero-Junio", "Agosto-Enero"));
        txtAnio = agregarCampo("Año", texto("txtAnio"));
        chkActivo = agregarCampo("Activo", activo("chkActivo"));
    }
}
