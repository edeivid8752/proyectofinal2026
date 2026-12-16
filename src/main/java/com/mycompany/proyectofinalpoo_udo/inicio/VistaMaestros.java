package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaMaestros extends VistaModulo {
    public final JTextField txtNombreUsuario;
    public final JPasswordField txtContrasena;
    public final JComboBox<String> cmbTipoUsuario;
    public final JTextField txtNombreCompleto;
    public final JTextField txtApellidoPaterno;
    public final JTextField txtApellidoMaterno;
    public final JCheckBox chkActivo;

    public VistaMaestros() {
        super("Maestros", "ID", "Usuario", "Tipo", "Nombre completo", "Activo");
        txtNombreUsuario = agregarCampo("Nombre de usuario", texto("txtNombreUsuario"));
        txtContrasena = agregarCampo("Contraseña", clave("txtContrasena"));
        cmbTipoUsuario = agregarCampo("Tipo de usuario", combo("cmbTipoUsuario", "maestro", "prefecto", "admin"));
        txtNombreCompleto = agregarCampo("Nombre completo", texto("txtNombreCompleto"));
        txtApellidoPaterno = agregarCampo("Apellido paterno", texto("txtApellidoPaterno"));
        txtApellidoMaterno = agregarCampo("Apellido materno", texto("txtApellidoMaterno"));
        chkActivo = agregarCampo("Activo", activo("chkActivo"));
    }
}
