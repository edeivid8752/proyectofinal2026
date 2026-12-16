package com.mycompany.proyectofinalpoo_udo.inicio;

import javax.swing.*;

public final class VistaHorarios extends VistaModulo {
    public final JComboBox<String> cmbDiaSemana;
    public final JComboBox<String> cmbBloque;
    public final JTextField txtHoraInicio;
    public final JTextField txtHoraFin;

    public VistaHorarios() {
        super("Horarios", "ID", "Día", "Bloque", "Hora inicio", "Hora fin");
        cmbDiaSemana = agregarCampo("Día de la semana", combo("cmbDiaSemana", "Lunes", "Martes", "Miércoles", "Jueves", "Viernes"));
        cmbBloque = agregarCampo("Bloque (1-8)", combo("cmbBloque", "1", "2", "3", "4", "5", "6", "7", "8"));
        txtHoraInicio = agregarCampo("Hora de inicio", texto("txtHoraInicio"));
        txtHoraFin = agregarCampo("Hora de fin", texto("txtHoraFin"));
    }
}
