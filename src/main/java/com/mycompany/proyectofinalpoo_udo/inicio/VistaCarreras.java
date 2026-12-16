package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaCarreras extends VistaModulo {
    public final JTextField txtNombreCarrera;
    public final JTextField txtCodigoCarrera;
    public final JCheckBox chkActivo;

    public VistaCarreras() {
        super("Carreras", "ID", "Código", "Nombre de la carrera", "Activo");
        txtNombreCarrera = agregarCampo("Nombre de la carrera", texto("txtNombreCarrera"));
        txtCodigoCarrera = agregarCampo("Código de carrera", texto("txtCodigoCarrera"));
        chkActivo = agregarCampo("Activo", activo("chkActivo"));
    }
}
