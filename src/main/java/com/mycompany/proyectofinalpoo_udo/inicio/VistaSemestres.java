package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaSemestres extends VistaModulo {
    public final JComboBox<String> cmbCarrera;
    public final JComboBox<String> cmbNumeroSemestre;
    public final JTextField txtNombreSemestre;

    public VistaSemestres() {
        super("Semestres", "ID", "Carrera", "Número", "Nombre");
        cmbCarrera = agregarCampo("Carrera", combo("cmbCarrera"));
        cmbNumeroSemestre = agregarCampo("Número de semestre (1-12)", combo("cmbNumeroSemestre", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"));
        txtNombreSemestre = agregarCampo("Nombre del semestre", texto("txtNombreSemestre"));
    }
}
