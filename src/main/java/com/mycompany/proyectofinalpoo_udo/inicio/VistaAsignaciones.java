package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaAsignaciones extends VistaModulo {
    public final JComboBox<String> cmbGrupo;
    public final JComboBox<String> cmbMateria;
    public final JComboBox<String> cmbMaestro;
    public final JComboBox<String> cmbHorario;

    public VistaAsignaciones() {
        super("Asignaciones", "ID", "Grupo", "Materia", "Maestro", "Horario");
        cmbGrupo = agregarCampo("Grupo", combo("cmbGrupo"));
        cmbMateria = agregarCampo("Materia", combo("cmbMateria"));
        cmbMaestro = agregarCampo("Maestro", combo("cmbMaestro"));
        cmbHorario = agregarCampo("Horario", combo("cmbHorario"));
    }
}
