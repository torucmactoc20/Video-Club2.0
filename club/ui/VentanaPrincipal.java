package club.ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import club.dominio.*;
import club.excepcion.ContenidoNoDisponibleException;

public class VentanaPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private Videoclub videoclub;

    // Componentes: Suscriptores
    private JTextField txtDniSocio, txtNombreSocio, txtApellidoSocio;
    private JComboBox<String> cbPlanSocio;
    private JTable tablaSocios;
    private DefaultTableModel modeloSocios;

    // Componentes: Contenidos
    private JTextField txtIdContenido, txtTituloContenido, txtGeneroContenido;
    private JComboBox<String> cbTipoContenido;
    private JTable tablaContenidos;
    private DefaultTableModel modeloContenidos;

    // Componentes dinámicos de entrada mutable
    private JTextField txtCampo1, txtCampo2;
    private JLabel lblCampo1, lblCampo2;

    // Componentes: Operaciones
    private JTextField txtDniOperacion, txtTituloOperacion;

    public VentanaPrincipal(Videoclub videoclub) {
        this.videoclub = videoclub;

        setTitle("Videoclub / Streaming - Panel de Administración");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane panelPestanas = new JTabbedPane();
        panelPestanas.addTab("Suscriptores / Usuarios", crearPanelSuscriptores());
        panelPestanas.addTab("Catálogo de Contenidos", crearPanelContenidos());
        panelPestanas.addTab("Alquileres y Devoluciones", crearPanelOperaciones());

        add(panelPestanas);

        actualizarTablaSocios();
        actualizarTablaContenidos();
    }

    private JPanel crearPanelSuscriptores() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelForm = new JPanel(new GridLayout(5, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Carga de Usuarios / Clientes"));

        panelForm.add(new JLabel("DNI:"));
        txtDniSocio = new JTextField();
        panelForm.add(txtDniSocio);

        panelForm.add(new JLabel("Nombre:"));
        txtNombreSocio = new JTextField();
        panelForm.add(txtNombreSocio);

        panelForm.add(new JLabel("Apellido:"));
        txtApellidoSocio = new JTextField();
        panelForm.add(txtApellidoSocio);

        panelForm.add(new JLabel("Plan / Tipo:"));
        cbPlanSocio = new JComboBox<>(new String[]{"Basico", "Premium"});
        panelForm.add(cbPlanSocio);

        JButton btnGuardar = new JButton("Registrar Suscriptor");
        panelForm.add(btnGuardar);
        panel.add(panelForm, BorderLayout.NORTH);

        String[] columnas = {"DNI", "Apellido", "Nombre", "Detalle de Plan"};
        modeloSocios = new DefaultTableModel(columnas, 0);
        tablaSocios = new JTable(modeloSocios);
        panel.add(new JScrollPane(tablaSocios), BorderLayout.CENTER);

        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int dni = Integer.parseInt(txtDniSocio.getText().trim());
                    String nom = txtNombreSocio.getText().trim();
                    String ape = txtApellidoSocio.getText().trim();
                    String plan = (String) cbPlanSocio.getSelectedItem();

                    if (nom.isEmpty() || ape.isEmpty()) {
                        JOptionPane.showMessageDialog(VentanaPrincipal.this, "Campos vacíos detectados.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    videoclub.registrarPersona(new Suscriptor(dni, nom, ape, plan));
                    actualizarTablaSocios();
                    txtDniSocio.setText("");
                    txtNombreSocio.setText("");
                    txtApellidoSocio.setText("");
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Usuario registrado y guardado.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "El DNI ingresado no es válido.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private JPanel crearPanelContenidos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelForm = new JPanel(new GridLayout(7, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Carga de Productos / Materiales"));

        panelForm.add(new JLabel("Tipo de Elemento:"));
        cbTipoContenido = new JComboBox<>(new String[]{"Pelicula", "Serie", "Documental"});
        panelForm.add(cbTipoContenido);

        panelForm.add(new JLabel("ID Único:"));
        txtIdContenido = new JTextField();
        panelForm.add(txtIdContenido);

        panelForm.add(new JLabel("Título:"));
        txtTituloContenido = new JTextField();
        panelForm.add(txtTituloContenido);

        panelForm.add(new JLabel("Género:"));
        txtGeneroContenido = new JTextField();
        panelForm.add(txtGeneroContenido);

        lblCampo1 = new JLabel("Duración (min):");
        txtCampo1 = new JTextField();
        panelForm.add(lblCampo1);
        panelForm.add(txtCampo1);

        lblCampo2 = new JLabel("Director:");
        txtCampo2 = new JTextField();
        panelForm.add(lblCampo2);
        panelForm.add(txtCampo2);

        JButton btnGuardarCont = new JButton("Agregar al Catálogo");
        panelForm.add(btnGuardarCont);
        panel.add(panelForm, BorderLayout.NORTH);

        String[] columnas = {"ID", "Título", "Género", "Clase", "Estado", "Atributos Específicos"};
        modeloContenidos = new DefaultTableModel(columnas, 0);
        tablaContenidos = new JTable(modeloContenidos);
        panel.add(new JScrollPane(tablaContenidos), BorderLayout.CENTER);

        cbTipoContenido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String select = (String) cbTipoContenido.getSelectedItem();
                if ("Pelicula".equals(select)) {
                    lblCampo1.setText("Duración (min):");
                    lblCampo2.setText("Director:");
                } else if ("Serie".equals(select)) {
                    lblCampo1.setText("Temporadas:");
                    lblCampo2.setText("Duración Ep (promedio):");
                } else if ("Documental".equals(select)) {
                    lblCampo1.setText("Temática:");
                    lblCampo2.setText("Duración (min):");
                }
            }
        });

        btnGuardarCont.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtIdContenido.getText().trim());
                    String tit = txtTituloContenido.getText().trim();
                    String gen = txtGeneroContenido.getText().trim();
                    String tipo = (String) cbTipoContenido.getSelectedItem();

                    if (tit.isEmpty() || gen.isEmpty() || txtCampo1.getText().isEmpty() || txtCampo2.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(VentanaPrincipal.this, "Por favor complete todo el formulario.", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    Contenido nuevo = null;
                    if ("Pelicula".equals(tipo)) {
                        nuevo = new Pelicula(id, tit, gen, Double.parseDouble(txtCampo1.getText()), txtCampo2.getText());
                    } else if ("Serie".equals(tipo)) {
                        nuevo = new Serie(id, tit, gen, Integer.parseInt(txtCampo1.getText()), Double.parseDouble(txtCampo2.getText()));
                    } else if ("Documental".equals(tipo)) {
                        nuevo = new Documental(id, tit, gen, txtCampo1.getText(), Double.parseDouble(txtCampo2.getText()));
                    }

                    if (nuevo != null) {
                        videoclub.agregarContenido(nuevo);
                        actualizarTablaContenidos();
                        txtIdContenido.setText("");
                        txtTituloContenido.setText("");
                        txtGeneroContenido.setText("");
                        txtCampo1.setText("");
                        txtCampo2.setText("");
                        JOptionPane.showMessageDialog(VentanaPrincipal.this, "Material indexado correctamente.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Error de parseo en datos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private JPanel crearPanelOperaciones() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 5, 5));
        panelCampos.setBorder(BorderFactory.createTitledBorder("Datos de Operación"));
        panelCampos.add(new JLabel("DNI del Suscriptor:"));
        txtDniOperacion = new JTextField();
        panelCampos.add(txtDniOperacion);
        panelCampos.add(new JLabel("Título del Contenido:"));
        txtTituloOperacion = new JTextField();
        panelCampos.add(txtTituloOperacion);

        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton btnAlquilar = new JButton("Alquilar / Reproducir");
        JButton btnDevolver = new JButton("Procesar Devolución");
        panelBotones.add(btnAlquilar);
        panelBotones.add(btnDevolver);

        panel.add(panelCampos);
        panel.add(panelBotones);

        btnAlquilar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int dni = Integer.parseInt(txtDniOperacion.getText().trim());
                    String tit = txtTituloOperacion.getText().trim();
                    videoclub.alquilarContenido(dni, tit);
                    actualizarTablaContenidos();
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "¡Alquiler concretado con éxito!");
                } catch (ContenidoNoDisponibleException ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, ex.getMessage(), "Estado No Disponible", JOptionPane.WARNING_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDevolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int dni = Integer.parseInt(txtDniOperacion.getText().trim());
                    String tit = txtTituloOperacion.getText().trim();
                    videoclub.devolverContenido(dni, tit);
                    actualizarTablaContenidos();
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, "Devolución registrada en el sistema.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaPrincipal.this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        return panel;
    }

    private void actualizarTablaSocios() {
        modeloSocios.setRowCount(0);
        for (Persona p : videoclub.getPersonas()) {
            modeloSocios.addRow(new Object[]{p.getDni(), p.getApellido(), p.getNombre(), p.toString()});
        }
    }

    private void actualizarTablaContenidos() {
        modeloContenidos.setRowCount(0);
        for (Contenido c : videoclub.getCatalogo()) {
            String desc = "";
            if (c instanceof Pelicula) desc = "Director: " + ((Pelicula) c).getDirector();
            else if (c instanceof Serie) desc = "Temporadas: " + ((Serie) c).getTemporadas();
            else if (c instanceof Documental) desc = "Eje: " + ((Documental) c).getTematica();

            modeloContenidos.addRow(new Object[]{
                c.getId(), c.getTitulo(), c.getGenero(), c.getClass().getSimpleName(), c.getEstado(), desc
            });
        }
    }
}