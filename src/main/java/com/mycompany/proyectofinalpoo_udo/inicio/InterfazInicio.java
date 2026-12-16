package com.mycompany.proyectofinalpoo_udo.inicio;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import static com.mycompany.proyectofinalpoo_udo.inicio.VistaModulo.*;

public final class InterfazInicio extends JPanel {
    private static final String[] OPCIONES = {"Inicio", "Carreras", "Semestres", "Materias", "Plan de estudios", "Maestros", "Horarios", "Grupos", "Asignaciones", "Alumnos", "Asistencias", "Atenciones"};
    public final VistaCarreras carreras = new VistaCarreras();
    public final VistaSemestres semestres = new VistaSemestres();
    public final VistaMaterias materias = new VistaMaterias();
    public final VistaPlanEstudios planEstudios = new VistaPlanEstudios();
    public final VistaMaestros maestros = new VistaMaestros();
    public final VistaHorarios horarios = new VistaHorarios();
    public final VistaGrupos grupos = new VistaGrupos();
    public final VistaAsignaciones asignaciones = new VistaAsignaciones();
    public final VistaAlumnos alumnos = new VistaAlumnos();
    public final VistaAsistencias asistencias = new VistaAsistencias();
    public final VistaAtencionesAlumnos atenciones = new VistaAtencionesAlumnos();
    public final JList<String> menu = new JList<>(OPCIONES);
    private final CardLayout distribucion = new CardLayout();
    private final JPanel contenido = new JPanel(distribucion);

    public InterfazInicio() {
        setLayout(new BorderLayout()); setBackground(FONDO);
        setPreferredSize(new Dimension(1160, 760));
        add(crearEncabezado(), BorderLayout.NORTH);
        add(crearMenu(), BorderLayout.WEST);
        contenido.add(crearInicio(), OPCIONES[0]);
        VistaModulo[] modulos = {carreras, semestres, materias, planEstudios, maestros, horarios, grupos, asignaciones, alumnos, asistencias, atenciones};
        for (int i = 0; i < modulos.length; i++) contenido.add(modulos[i], OPCIONES[i + 1]);
        add(contenido, BorderLayout.CENTER);
        menu.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && menu.getSelectedValue() != null) distribucion.show(contenido, menu.getSelectedValue());
        });
        menu.setSelectedIndex(0);
    }

    private JPanel crearEncabezado() {
        JPanel p = new JPanel(new BorderLayout(20, 0));
        p.setBackground(AZUL); p.setBorder(new EmptyBorder(18, 22, 18, 22));
        p.add(etiqueta("SISTEMA DE ASISTENCIA ESCOLAR", 22, Font.BOLD, Color.WHITE), BorderLayout.WEST);
        p.add(etiqueta("Panel académico  |  Usuario", 13, Font.PLAIN, new Color(222, 232, 244)), BorderLayout.EAST);
        return p;
    }

    private JPanel crearMenu() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setBackground(MENU); p.setPreferredSize(new Dimension(210, 0));
        p.setBorder(new EmptyBorder(18, 10, 16, 10));
        JLabel titulo = etiqueta("MENÚ PRINCIPAL", 14, Font.BOLD, Color.WHITE);
        titulo.setBorder(new EmptyBorder(0, 10, 0, 0));
        p.add(titulo, BorderLayout.NORTH);
        menu.setName("menuNavegacion"); menu.setBackground(MENU);
        menu.setForeground(Color.WHITE); menu.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        menu.setFixedCellHeight(42);
        menu.setCellRenderer(new DefaultListCellRenderer() {
            @Override public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice, boolean seleccionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, seleccionado, foco);
                setFont(new Font(Font.SANS_SERIF, seleccionado ? Font.BOLD : Font.PLAIN, 14));
                setOpaque(true); setForeground(Color.WHITE);
                setBackground(seleccionado ? new Color(48, 102, 155) : MENU);
                setBorder(new EmptyBorder(0, 12, 0, 8));
                return this;
            }
        });
        JScrollPane scroll = new JScrollPane(menu);
        scroll.setBorder(null); scroll.getViewport().setBackground(MENU);
        p.add(scroll, BorderLayout.CENTER);
        return p;
    }

    private JPanel crearInicio() {
        JPanel p = new JPanel(new BorderLayout(0, 24));
        p.setBackground(FONDO); p.setBorder(new EmptyBorder(26, 28, 26, 28));
        JPanel titulo = new JPanel(); titulo.setOpaque(false);
        titulo.setLayout(new BoxLayout(titulo, BoxLayout.Y_AXIS));
        titulo.add(etiqueta("Menú principal", 27, Font.BOLD, AZUL));
        titulo.add(Box.createVerticalStrut(7));
        titulo.add(etiqueta("Catálogo académico / Inicio", 13, Font.PLAIN, SECUNDARIO));
        p.add(titulo, BorderLayout.NORTH);
        JPanel tarjetas = new JPanel(new GridLayout(2, 2, 20, 20)); tarjetas.setOpaque(false);
        tarjetas.add(crearTarjeta("Catálogos", "Carreras · Semestres · Materias"));
        tarjetas.add(crearTarjeta("Organización", "Plan de estudios · Grupos · Horarios"));
        tarjetas.add(crearTarjeta("Personal", "Maestros · Asignaciones"));
        tarjetas.add(crearTarjeta("Escolares", "Alumnos · Asistencias · Atenciones"));
        tarjetas.setPreferredSize(new Dimension(0, 320));
        JPanel zona = new JPanel(new BorderLayout()); zona.setOpaque(false);
        zona.add(tarjetas, BorderLayout.NORTH); p.add(zona, BorderLayout.CENTER);
        return p;
    }

    private JPanel crearTarjeta(String titulo, String descripcion) {
        JPanel p = tarjeta(); p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.add(etiqueta(titulo, 21, Font.BOLD, MENU));
        p.add(Box.createVerticalStrut(16));
        p.add(etiqueta(descripcion, 13, Font.PLAIN, SECUNDARIO));
        return p;
    }
}
