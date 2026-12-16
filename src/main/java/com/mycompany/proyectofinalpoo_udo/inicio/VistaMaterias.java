package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaMaterias extends VistaModulo {
    public final JComboBox<String> cmbCarrera;
    public final JTextField txtNombreMateria;
    public final JTextField txtCodigoMateria;
    public final JComboBox<String> cmbTipoMateria;

    public VistaMaterias() {
        super("Materias", "ID", "Código", "Materia", "Carrera", "Tipo");
        cmbCarrera = agregarCampo("Carrera", combo("cmbCarrera"));
        txtNombreMateria = agregarCampo("Nombre de la materia", texto("txtNombreMateria"));
        txtCodigoMateria = agregarCampo("Código de materia", texto("txtCodigoMateria"));
        cmbTipoMateria = agregarCampo("Tipo de materia", combo("cmbTipoMateria", "disciplinaria", "profesional", "tecnica"));
    }
}
