package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaPlanEstudios extends VistaModulo {
    public final JComboBox<String> cmbCarrera;
    public final JComboBox<String> cmbSemestre;
    public final JComboBox<String> cmbMateria;

    public VistaPlanEstudios() {
        super("PlanEstudios", "ID", "Carrera", "Semestre", "Materia");
        cmbCarrera = agregarCampo("Carrera", combo("cmbCarrera"));
        cmbSemestre = agregarCampo("Semestre", combo("cmbSemestre"));
        cmbMateria = agregarCampo("Materia", combo("cmbMateria"));
    }
}
