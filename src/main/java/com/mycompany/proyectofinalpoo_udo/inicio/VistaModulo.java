package com.mycompany.proyectofinalpoo_udo.inicio;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public abstract class VistaModulo extends JPanel {
    static final Color FONDO = new Color(239, 243, 249);
    static final Color AZUL = new Color(24, 46, 73);
    static final Color MENU = new Color(31, 54, 80);
    static final Color BORDE = new Color(208, 218, 229);
    static final Color TEXTO = new Color(38, 56, 75);
    static final Color SECUNDARIO = new Color(100, 115, 132);
    static final Color CAMPO = new Color(249, 251, 253);

    public final JButton btnNuevoCaptura = boton("Nuevo", "btnNuevoCaptura", 0x496E94);
    public final JButton btnGuardar = boton("Guardar", "btnGuardar", 0x267A60);
    public final JButton btnModificar = boton("Modificar", "btnModificar", 0x3766A0);
    public final JButton btnCancelar = boton("Cancelar", "btnCancelar", 0xA66F2E);
    public final JButton btnCerrarCaptura = boton("Cerrar", "btnCerrarCaptura", 0x616C79);
    public final JButton btnBuscar = boton("Buscar", "btnBuscar", 0x316B9D);
    public final JButton btnNuevoConsulta = boton("Nuevo", "btnNuevoConsulta", 0x496E94);
    public final JButton btnEditar = boton("Editar", "btnEditar", 0x3766A0);
    public final JButton btnEliminar = boton("Eliminar", "btnEliminar", 0xAD4848);
    public final JButton btnCerrarConsulta = boton("Cerrar", "btnCerrarConsulta", 0x616C79);
    public final JTextField txtBuscar = texto("txtBuscar");
    public final JTable tablaDatos;
    public final DefaultTableModel modeloTabla;
    public final JTabbedPane pestanas = new JTabbedPane();
    private final JLabel titulo = etiqueta("", 25, Font.BOLD, AZUL);
    private final JLabel ruta = etiqueta("", 13, Font.PLAIN, SECUNDARIO);
    private final JPanel campos = new JPanel(new GridBagLayout());
    private int cantidadCampos;
    private final String modulo;

    protected VistaModulo(String modulo, String... columnas) {
        this.modulo = modulo;
        setLayout(new BorderLayout(0, 18));
        setBackground(FONDO);
        setBorder(new EmptyBorder(24, 26, 24, 26));
        JPanel encabezado = new JPanel();
        encabezado.setOpaque(false);
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        ruta.setAlignmentX(Component.LEFT_ALIGNMENT);
        encabezado.add(titulo);
        encabezado.add(Box.createVerticalStrut(5));
        encabezado.add(ruta);
        add(encabezado, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaDatos = new JTable(modeloTabla);
        tablaDatos.setName("tablaDatos");
        tablaDatos.setRowHeight(34);
        tablaDatos.setFillsViewportHeight(true);
        tablaDatos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaDatos.setShowVerticalLines(false);
        tablaDatos.setGridColor(new Color(232, 237, 243));
        tablaDatos.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        tablaDatos.setForeground(TEXTO);
        tablaDatos.setSelectionBackground(new Color(211, 226, 241));
        tablaDatos.setSelectionForeground(AZUL);
        tablaDatos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object value, boolean selected, boolean focused, int row, int col) {
                super.getTableCellRendererComponent(t, value, selected, focused, row, col);
                if (!selected) { setBackground(row % 2 == 0 ? Color.WHITE : CAMPO); setForeground(TEXTO); }
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return this;
            }
        });
        JTableHeader header = tablaDatos.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 35));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(JTable t, Object value, boolean selected, boolean focused, int row, int col) {
                super.getTableCellRendererComponent(t, value, selected, focused, row, col);
                setOpaque(true); setBackground(new Color(35, 65, 96)); setForeground(Color.WHITE);
                setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
                setBorder(new EmptyBorder(0, 8, 0, 5));
                return this;
            }
        });
        campos.setOpaque(false);
        pestanas.setName("pestanas");
        pestanas.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        pestanas.addTab("Captura", crearCaptura());
        pestanas.addTab("Consulta", crearConsulta());
        pestanas.addChangeListener(e -> actualizarTitulo());
        add(pestanas, BorderLayout.CENTER);
        actualizarTitulo();
    }

    private void actualizarTitulo() {
        String tipo = pestanas.getSelectedIndex() == 1 ? "Consulta" : "Captura";
        titulo.setText(tipo + " de " + modulo);
        ruta.setText("Catálogo académico / " + tipo);
    }

    private JPanel crearCaptura() {
        JPanel tarjeta = tarjeta();
        tarjeta.setLayout(new BorderLayout(0, 16));
        tarjeta.add(etiqueta("Información del registro", 17, Font.BOLD, TEXTO), BorderLayout.NORTH);
        JPanel zona = new JPanel(new BorderLayout());
        zona.setOpaque(false);
        zona.add(campos, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(zona);
        scroll.setBorder(new EmptyBorder(0, 0, 0, 0));
        scroll.setViewportBorder(new EmptyBorder(0, 0, 0, 0));
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        tarjeta.add(scroll, BorderLayout.CENTER);
        tarjeta.add(filaBotones(btnNuevoCaptura, btnGuardar, btnModificar, btnCancelar, btnCerrarCaptura), BorderLayout.SOUTH);
        return envolver(tarjeta);
    }

    private JPanel crearConsulta() {
        JPanel tarjeta = tarjeta();
        tarjeta.setLayout(new BorderLayout(0, 18));
        JPanel arriba = new JPanel(new BorderLayout(10, 8));
        arriba.setOpaque(false);
        arriba.add(etiqueta("Buscar registro", 17, Font.BOLD, TEXTO), BorderLayout.NORTH);
        txtBuscar.setToolTipText("Nombre, código o palabra clave...");
        txtBuscar.putClientProperty("JTextField.placeholderText", "Nombre, código o palabra clave...");
        arriba.add(txtBuscar, BorderLayout.CENTER);
        arriba.add(btnBuscar, BorderLayout.EAST);
        tarjeta.add(arriba, BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(tablaDatos);
        scroll.setBorder(new LineBorder(BORDE));
        scroll.getViewport().setBackground(Color.WHITE);
        tarjeta.add(scroll, BorderLayout.CENTER);
        tarjeta.add(filaBotones(btnNuevoConsulta, btnEditar, btnEliminar, btnCerrarConsulta), BorderLayout.SOUTH);
        return envolver(tarjeta);
    }

    private static JPanel envolver(JPanel tarjeta) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(FONDO);
        panel.setBorder(new EmptyBorder(8, 0, 8, 0));
        panel.add(tarjeta, BorderLayout.CENTER);
        return panel;
    }

    protected final <T extends JComponent> T agregarCampo(String nombre, T componente) {
        int columna = cantidadCampos / 5;
        int fila = cantidadCampos % 5;
        cantidadCampos++;
        JPanel bloque = new JPanel(new BorderLayout(0, 6));
        bloque.setOpaque(false);
        JLabel label = etiqueta(nombre, 13, Font.BOLD, TEXTO);
        label.setLabelFor(componente);
        bloque.add(label, BorderLayout.NORTH);
        bloque.add(componente, BorderLayout.CENTER);
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = columna; g.gridy = fila; g.anchor = GridBagConstraints.NORTHWEST;
        g.fill = GridBagConstraints.HORIZONTAL; g.weightx = 0.5;
        g.insets = new Insets(0, 0, 12, 22);
        campos.add(bloque, g);
        if (columna == 0) {
            Component relleno = Box.createHorizontalStrut(240);
            relleno.setName("relleno" + fila);
            GridBagConstraints h = new GridBagConstraints();
            h.gridx = 1; h.gridy = fila; h.weightx = 0.5; h.fill = GridBagConstraints.HORIZONTAL;
            campos.add(relleno, h);
        } else {
            for (Component c : campos.getComponents()) {
                if (("relleno" + fila).equals(c.getName())) { campos.remove(c); break; }
            }
        }
        return componente;
    }

    static JPanel tarjeta() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(new LineBorder(BORDE, 1, true), new EmptyBorder(20, 20, 20, 20)));
        return p;
    }

    static JLabel etiqueta(String texto, int tam, int estilo, Color color) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font(Font.SANS_SERIF, estilo, tam)); l.setForeground(color);
        return l;
    }

    static JButton boton(String texto, String nombre, int color) {
        JButton b = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D d = (Graphics2D) g.create();
                d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                d.setColor(getBackground());
                d.fillRoundRect(0, 0, getWidth(), getHeight(), 9, 9);
                d.dispose();
                super.paintComponent(g);
            }
        };
        b.setName(nombre); b.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        b.setBackground(new Color(color)); b.setForeground(Color.WHITE);
        b.setContentAreaFilled(false); b.setOpaque(false); b.setBorder(new EmptyBorder(10, 15, 10, 15));
        b.setFocusPainted(false); b.setPreferredSize(new Dimension(105, 38));
        return b;
    }

    private static JPanel filaBotones(JButton... botones) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        p.setOpaque(false);
        for (JButton b : botones) p.add(b);
        return p;
    }

    protected static JTextField texto(String nombre) {
        JTextField t = new JTextField(16); estiloCampo(t, nombre); return t;
    }
    protected static JPasswordField clave(String nombre) {
        JPasswordField t = new JPasswordField(16); estiloCampo(t, nombre); return t;
    }
    protected static JComboBox<String> combo(String nombre, String... opciones) {
        JComboBox<String> c = new JComboBox<>(); c.addItem("Seleccione...");
        for (String opcion : opciones) c.addItem(opcion);
        estiloCampo(c, nombre); return c;
    }
    protected static JCheckBox activo(String nombre) {
        JCheckBox c = new JCheckBox("Sí", true); estiloCampo(c, nombre); c.setOpaque(true); return c;
    }
    protected static JButton fotografia(String nombre) {
        JButton b = new JButton("Seleccionar imagen..."); estiloCampo(b, nombre); return b;
    }
    private static void estiloCampo(JComponent c, String nombre) {
        c.setName(nombre); c.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        c.setForeground(TEXTO); c.setBackground(CAMPO);
        c.setBorder(new CompoundBorder(new LineBorder(BORDE), new EmptyBorder(3, 7, 3, 7)));
        c.setPreferredSize(new Dimension(240, 32));
    }
}
