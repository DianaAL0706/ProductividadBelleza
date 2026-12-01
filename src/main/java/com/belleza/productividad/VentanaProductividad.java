
package com.belleza.productividad;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class VentanaProductividad extends JFrame {

    private final JTextField txtMaquina = new JTextField();
    private final JTextField txtFecha = new JTextField(
            LocalDate.now().toString());
    private final JTextField txtProgramadas = new JTextField();
    private final JTextField txtProducidas = new JTextField();
    private final JTextField txtHoras = new JTextField();

    private final JComboBox<String> cmbTurno = new JComboBox<>(
            new String[]{"Primer turno", "Segundo turno", "Tercer turno"});

    private final JLabel lblCumplimiento = new JLabel("0.00 %");
    private final JLabel lblUnidadesHora = new JLabel("0.00");

    private final IndicadoresProductividad indicadores =
            new IndicadoresProductividad();

    private final Path archivo = Paths.get(
            System.getProperty("user.home"),
            "ProductividadBelleza", "produccion.csv");

    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{
                "Centro máquina", "Fecha", "Turno",
                "Programadas", "Producidas", "Horas",
                "Cumplimiento (%)", "Unidades/hora"
            }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabla = new JTable(modelo);

    public VentanaProductividad() {

        setTitle("Sistema de Productividad Belleza");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Color azul = new Color(23, 54, 93);

        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        JPanel encabezado = new JPanel(new GridLayout(2, 1));
        encabezado.setBackground(azul);
        encabezado.setBorder(BorderFactory.createEmptyBorder(
                15, 15, 15, 15));

        JLabel titulo = new JLabel(
                "Sistema de Productividad Belleza");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel(
                "Registro y monitoreo de producción");
        subtitulo.setForeground(Color.WHITE);

        encabezado.add(titulo);
        encabezado.add(subtitulo);

        JPanel formulario = new JPanel(new GridLayout(3, 4, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder(
                "Datos de producción"));

        formulario.add(new JLabel("Centro máquina:"));
        formulario.add(txtMaquina);
        formulario.add(new JLabel("Fecha (AAAA-MM-DD):"));
        formulario.add(txtFecha);

        formulario.add(new JLabel("Turno:"));
        formulario.add(cmbTurno);
        formulario.add(new JLabel("Unidades programadas:"));
        formulario.add(txtProgramadas);

        formulario.add(new JLabel("Unidades producidas:"));
        formulario.add(txtProducidas);
        formulario.add(new JLabel("Horas de operación:"));
        formulario.add(txtHoras);

        JPanel resultados = new JPanel(new GridLayout(1, 4, 10, 10));
        resultados.setBorder(BorderFactory.createTitledBorder(
                "Indicadores de productividad"));

        lblCumplimiento.setFont(
                new Font("SansSerif", Font.BOLD, 22));
        lblCumplimiento.setForeground(new Color(0, 120, 70));

        lblUnidadesHora.setFont(
                new Font("SansSerif", Font.BOLD, 22));
        lblUnidadesHora.setForeground(azul);

        resultados.add(new JLabel("Cumplimiento:"));
        resultados.add(lblCumplimiento);
        resultados.add(new JLabel("Unidades por hora:"));
        resultados.add(lblUnidadesHora);

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnRegistrar.setBackground(azul);
        btnRegistrar.setForeground(Color.WHITE);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnRegistrar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel superior = new JPanel();
        superior.setLayout(new BoxLayout(superior, BoxLayout.Y_AXIS));

        superior.add(encabezado);
        superior.add(Box.createVerticalStrut(10));
        superior.add(formulario);
        superior.add(resultados);
        superior.add(botones);

        tabla.setRowHeight(25);
        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        tabla.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder(
                "Registros de producción"));

        principal.add(superior, BorderLayout.NORTH);
        principal.add(scroll, BorderLayout.CENTER);

        JLabel pie = new JLabel(
                "Productividad Belleza | Versión 1.0.0");
        principal.add(pie, BorderLayout.SOUTH);

        add(principal);

        btnRegistrar.addActionListener(e -> registrar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarRegistro();
            }
        });

        cargarDatos();
    }

    private Object[] obtenerDatos() {

        String maquina = txtMaquina.getText().trim();
        String fecha = txtFecha.getText().trim();
        String turno = cmbTurno.getSelectedItem().toString();

        if (maquina.isEmpty() || maquina.contains(";")
                || maquina.contains("\"")) {
            throw new IllegalArgumentException(
                    "Ingresa un centro máquina válido.");
        }

        LocalDate.parse(fecha);

        double programadas = Double.parseDouble(
                txtProgramadas.getText().trim());

        double producidas = Double.parseDouble(
                txtProducidas.getText().trim());

        double horas = Double.parseDouble(
                txtHoras.getText().trim());

        double cumplimiento = indicadores.calcularCumplimiento(
                programadas, producidas);

        double unidadesHora = indicadores.calcularUnidadesPorHora(
                producidas, horas);

        if (!Double.isFinite(cumplimiento)
                || !Double.isFinite(unidadesHora)) {
            throw new IllegalArgumentException(
                    "Los indicadores exceden el rango permitido.");
        }

        String cumplimientoTexto = String.format(
                Locale.US, "%.2f", cumplimiento);

        String unidadesHoraTexto = String.format(
                Locale.US, "%.2f", unidadesHora);

        lblCumplimiento.setText(cumplimientoTexto + " %");
        lblUnidadesHora.setText(unidadesHoraTexto);

        return new Object[]{
            maquina, fecha, turno, programadas,
            producidas, horas, cumplimientoTexto,
            unidadesHoraTexto
        };
    }

    private void registrar() {

        try {
            Object[] datos = obtenerDatos();
            modelo.addRow(datos);

            if (!guardarDatos()) {
                modelo.removeRow(modelo.getRowCount() - 1);
                return;
            }

            JOptionPane.showMessageDialog(this,
                    "Registro guardado correctamente.");

        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void modificar() {

        int fila = obtenerFilaSeleccionada();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un registro para modificar.");
            return;
        }

        try {
            Object[] datos = obtenerDatos();
            Object[] anteriores = new Object[modelo.getColumnCount()];

            for (int i = 0; i < datos.length; i++) {
                anteriores[i] = modelo.getValueAt(fila, i);
            }

            for (int i = 0; i < datos.length; i++) {
                modelo.setValueAt(datos[i], fila, i);
            }

            if (!guardarDatos()) {
                for (int i = 0; i < anteriores.length; i++) {
                    modelo.setValueAt(anteriores[i], fila, i);
                }
                return;
            }

            JOptionPane.showMessageDialog(this,
                    "Registro modificado correctamente.");

        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void eliminar() {

        int fila = obtenerFilaSeleccionada();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un registro para eliminar.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar el registro seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {

            Object[] anteriores = new Object[modelo.getColumnCount()];

            for (int i = 0; i < anteriores.length; i++) {
                anteriores[i] = modelo.getValueAt(fila, i);
            }

            modelo.removeRow(fila);

            if (!guardarDatos()) {
                modelo.insertRow(fila, anteriores);
                return;
            }

            limpiar();

            JOptionPane.showMessageDialog(this,
                    "Registro eliminado correctamente.");
        }
    }

    private int obtenerFilaSeleccionada() {

        int fila = tabla.getSelectedRow();

        return fila == -1
                ? -1
                : tabla.convertRowIndexToModel(fila);
    }

    private void seleccionarRegistro() {

        int fila = obtenerFilaSeleccionada();

        if (fila == -1) {
            return;
        }

        txtMaquina.setText(modelo.getValueAt(fila, 0).toString());
        txtFecha.setText(modelo.getValueAt(fila, 1).toString());

        cmbTurno.setSelectedItem(
                modelo.getValueAt(fila, 2).toString());

        txtProgramadas.setText(
                modelo.getValueAt(fila, 3).toString());

        txtProducidas.setText(
                modelo.getValueAt(fila, 4).toString());

        txtHoras.setText(modelo.getValueAt(fila, 5).toString());

        lblCumplimiento.setText(
                modelo.getValueAt(fila, 6).toString() + " %");

        lblUnidadesHora.setText(
                modelo.getValueAt(fila, 7).toString());
    }

    private void limpiar() {

        tabla.clearSelection();

        txtMaquina.setText("");
        txtFecha.setText(LocalDate.now().toString());
        cmbTurno.setSelectedIndex(0);
        txtProgramadas.setText("");
        txtProducidas.setText("");
        txtHoras.setText("");

        lblCumplimiento.setText("0.00 %");
        lblUnidadesHora.setText("0.00");

        txtMaquina.requestFocus();
    }

    private boolean guardarDatos() {

        try {
            Files.createDirectories(archivo.getParent());

            List<String> lineas = new ArrayList<>();

            lineas.add("Maquina;Fecha;Turno;Programadas;"
                    + "Producidas;Horas;Cumplimiento;UnidadesHora");

            for (int fila = 0; fila < modelo.getRowCount(); fila++) {

                StringBuilder linea = new StringBuilder();

                for (int columna = 0;
                        columna < modelo.getColumnCount(); columna++) {

                    if (columna > 0) {
                        linea.append(";");
                    }

                    linea.append(modelo.getValueAt(fila, columna));
                }

                lineas.add(linea.toString());
            }

            Path temporal = Files.createTempFile(
                    archivo.getParent(), "produccion-", ".tmp");

            try {
                Files.write(temporal, lineas, StandardCharsets.UTF_8);
                Files.move(temporal, archivo,
                        StandardCopyOption.REPLACE_EXISTING);
            } finally {
                Files.deleteIfExists(temporal);
            }

            return true;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "No fue posible guardar los datos: "
                    + e.getMessage(),
                    "Error de almacenamiento",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    private void cargarDatos() {

        if (!Files.exists(archivo)) {
            return;
        }

        try {
            List<String> lineas = Files.readAllLines(
                    archivo, StandardCharsets.UTF_8);

            List<Object[]> registros = new ArrayList<>();

            for (int i = 1; i < lineas.size(); i++) {

                String[] datos = lineas.get(i).split(";", -1);

                if (datos.length != 8) {
                    throw new IllegalArgumentException(
                            "Registro inválido en la línea " + (i + 1));
                }

                registros.add(datos);
            }

            for (Object[] registro : registros) {
                modelo.addRow(registro);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "No fue posible cargar los registros: "
                    + e.getMessage(),
                    "Error de lectura",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarError(Exception e) {

        String mensaje;

        if (e instanceof NumberFormatException) {
            mensaje = "Ingresa valores numéricos válidos.";
        } else if (e instanceof java.time.format.DateTimeParseException) {
            mensaje = "Ingresa la fecha en formato AAAA-MM-DD.";
        } else {
            mensaje = e.getMessage();
        }

        JOptionPane.showMessageDialog(this,
                mensaje,
                "Error de validación",
                JOptionPane.ERROR_MESSAGE);
    }
}
