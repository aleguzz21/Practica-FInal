/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package practicafinal;

/**
 *
 * @author DELL
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.Locale;

public class PracticaFinalGUI extends javax.swing.JFrame {

    // 1. Variable para almacenar el rol del usuario
    private String rolUsuario;
    private DefaultTableModel modeloTabla;
    private double totalGeneral = 0.0;

    // 2. Constructor por defecto (mantener si ya existe)
    public PracticaFinalGUI() {
        initComponents();
        colocarIconoVentana();
        inicializarModeloTabla();
        Locale.setDefault(Locale.US);
    }

    // 3. NUEVO CONSTRUCTOR que recibe el parámetro rol
    public PracticaFinalGUI(String rol) {
        initComponents();
        this.rolUsuario = rol;
        validarPermisos();
        colocarIconoVentana();
        inicializarModeloTabla();
        Locale.setDefault(Locale.US);
    }

    // 4. Colocar imagen arriba a la izquierda
    private void colocarIconoVentana() {
        try {
            java.net.URL urlIcono = getClass().getResource("/practicafinal/address_book_32x32.png");
            if (urlIcono != null) {
                setIconImage(new javax.swing.ImageIcon(urlIcono).getImage());
            } else {
                System.out.println("No se encontró la imagen en: /practicafinal/user_32x32.png");
            }
        } catch (Exception e) {
            System.out.println("Error al cargar icono: " + e.getMessage());
        }
    }

    // 5. Método para aplicar las restricciones según el rol
    private void validarPermisos() {
        if ("EMPLEADO".equalsIgnoreCase(this.rolUsuario)) {
            this.setTitle("Sistema de Facturación - Módulo Empleado");
            // Aquí ocultas o deshabilitas botones para el empleado
            // btnEliminar.setEnabled(false);
        } else if ("ADMIN".equalsIgnoreCase(this.rolUsuario)) {
            this.setTitle("Sistema de Facturación - Panel Administrador");
        }
    }

    // 6. configuramos la tabla para que coincida con la columna
    private void inicializarModeloTabla() {
        modeloTabla = (DefaultTableModel) jTable1.getModel();
    }

    // 7. buscamos el cliente en la base de datos
    private void buscarClientesPorRNC() {
        String rnc = TxtIdentificacionRNC1.getText().trim();
        if (rnc.isEmpty()) {
            return;
        }

        String sql = "SELECT Nombre FROM cliente WHERE RNC_Cedula = ?";
        try (Connection con = Conexion.getConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rnc);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                TxtNombreRazonSocial.setText(rs.getString("Nombre"));
            } else {
                // si el cliente mo existe, se registra con la venta
                TxtNombreRazonSocial.setText("");
                TxtNombreRazonSocial.requestFocus();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar cliente: " + e.getMessage());
        }
    }

    private void calcularPrecioItem() {
        String sistema = (String) BoxSeleccionar_Sistema.getSelectedItem();
        String suscripcion = (String) BoxSuscripcion_Licencias.getSelectedItem();

        if (sistema == null || sistema.startsWith("--") || suscripcion == null || suscripcion.startsWith("--")) {
            TxtPrecio_Pagar.setText("0.00");
            return;
        }
        double precioBase = 1000.0; // precio estandar

        //configuracion por tipo de software
        switch (sistema) {
            case "Suscripcion de Xbox":
                precioBase = 1500.0;
                break;
            case "Suscripcion de PS-Plus":
                precioBase = 1600.0;
                break;
            case "E-Books":
                precioBase = 800.0;
                break;
            case "Gift Card Spotify":
                precioBase = 500.0;
                break;
        }

        double multiplicador = 1.0;
        switch (suscripcion) {
            case "(1) Mes":
                multiplicador = 1.0;
                break;
            case "(3) Meses":
                multiplicador = 2.8;
                break;
            case "(6) Meses":
                multiplicador = 5.2;
                break;
            case "(12) Meses":
                multiplicador = 9.2;
                break;
            case "Vitalicio":
                multiplicador = 20.0;
                break;
        }
        double precioFinal = precioBase * multiplicador;
        TxtPrecio_Pagar.setText(String.format("%.2f", precioFinal));

    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PracticaFinalGUI.class.getName());

    /**
     * Creates new form PracticaFinalGUI
     */
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Pnl1 = new javax.swing.JPanel();
        Pnl2 = new javax.swing.JPanel();
        LblDatosDelCliente = new javax.swing.JLabel();
        LblIdentificacionRNC = new javax.swing.JLabel();
        TxtNombreRazonSocial = new javax.swing.JTextField();
        LblNombreRazonSocial = new javax.swing.JLabel();
        Separador1 = new javax.swing.JSeparator();
        TxtIdentificacionRNC1 = new javax.swing.JTextField();
        LblSeleccion_De_Software_Y_Licencias = new javax.swing.JLabel();
        LblSistemas_Licencias = new javax.swing.JLabel();
        BoxSeleccionar_Sistema = new javax.swing.JComboBox<>();
        LblCantidad_Licencias = new javax.swing.JLabel();
        TxtNumero_Licencias = new javax.swing.JTextField();
        LblPrecio_Pagar = new javax.swing.JLabel();
        TxtPrecio_Pagar = new javax.swing.JTextField();
        BtnAgregar_Licencia = new javax.swing.JButton();
        LblTiempo_De_Licencia = new javax.swing.JLabel();
        BoxSuscripcion_Licencias = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        Pnl3 = new javax.swing.JPanel();
        BtnEliminarSeleccionado = new javax.swing.JButton();
        BtnProcesarVenta = new javax.swing.JButton();
        LblTotalContratado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Pnl1.setBackground(new java.awt.Color(255, 255, 255));
        Pnl1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Pnl2.setBackground(new java.awt.Color(0, 102, 0));

        LblDatosDelCliente.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblDatosDelCliente.setForeground(new java.awt.Color(255, 255, 255));
        LblDatosDelCliente.setText("Datos del Cliente / Empresa");
        LblDatosDelCliente.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        LblIdentificacionRNC.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblIdentificacionRNC.setForeground(new java.awt.Color(255, 255, 255));
        LblIdentificacionRNC.setIcon(new javax.swing.ImageIcon(getClass().getResource("/practicafinal/user_32x32.png"))); // NOI18N
        LblIdentificacionRNC.setText("Identificacion / RNC");
        LblIdentificacionRNC.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        TxtNombreRazonSocial.setBackground(new java.awt.Color(255, 255, 255));
        TxtNombreRazonSocial.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TxtNombreRazonSocial.setForeground(new java.awt.Color(0, 0, 0));
        TxtNombreRazonSocial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNombreRazonSocialActionPerformed(evt);
            }
        });

        LblNombreRazonSocial.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblNombreRazonSocial.setForeground(new java.awt.Color(255, 255, 255));
        LblNombreRazonSocial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/practicafinal/buildings_32x32.png"))); // NOI18N
        LblNombreRazonSocial.setText("Nombre / Razon Social");

        Separador1.setBackground(new java.awt.Color(255, 255, 255));
        Separador1.setForeground(new java.awt.Color(255, 255, 255));

        TxtIdentificacionRNC1.setBackground(new java.awt.Color(255, 255, 255));
        TxtIdentificacionRNC1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TxtIdentificacionRNC1.setForeground(new java.awt.Color(0, 0, 0));
        TxtIdentificacionRNC1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtIdentificacionRNC1ActionPerformed(evt);
            }
        });

        LblSeleccion_De_Software_Y_Licencias.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblSeleccion_De_Software_Y_Licencias.setForeground(new java.awt.Color(255, 255, 255));
        LblSeleccion_De_Software_Y_Licencias.setText("Seleccion de Software y Licencias");
        LblSeleccion_De_Software_Y_Licencias.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        LblSistemas_Licencias.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblSistemas_Licencias.setForeground(new java.awt.Color(255, 255, 255));
        LblSistemas_Licencias.setText("Sistemas / Licencias");
        LblSistemas_Licencias.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        BoxSeleccionar_Sistema.setBackground(new java.awt.Color(51, 204, 0));
        BoxSeleccionar_Sistema.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        BoxSeleccionar_Sistema.setForeground(new java.awt.Color(255, 255, 255));
        BoxSeleccionar_Sistema.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--Selecciona un Software--", "Suscripcion de Xbox", "Suscripcion de PS-Plus", "E-Books", "Gift Card Spotify" }));
        BoxSeleccionar_Sistema.setToolTipText("");
        BoxSeleccionar_Sistema.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BoxSeleccionar_SistemaActionPerformed(evt);
            }
        });

        LblCantidad_Licencias.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblCantidad_Licencias.setForeground(new java.awt.Color(255, 255, 255));
        LblCantidad_Licencias.setText("Cantidad de Licencias");
        LblCantidad_Licencias.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        TxtNumero_Licencias.setBackground(new java.awt.Color(255, 255, 255));
        TxtNumero_Licencias.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        TxtNumero_Licencias.setForeground(new java.awt.Color(0, 0, 0));
        TxtNumero_Licencias.setToolTipText("");
        TxtNumero_Licencias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNumero_LicenciasActionPerformed(evt);
            }
        });

        LblPrecio_Pagar.setBackground(new java.awt.Color(255, 255, 255));
        LblPrecio_Pagar.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblPrecio_Pagar.setForeground(new java.awt.Color(255, 255, 255));
        LblPrecio_Pagar.setText("Precio a pagar ($)");
        LblPrecio_Pagar.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        TxtPrecio_Pagar.setEditable(false);
        TxtPrecio_Pagar.setBackground(new java.awt.Color(255, 255, 255));
        TxtPrecio_Pagar.setForeground(new java.awt.Color(0, 0, 0));
        TxtPrecio_Pagar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtPrecio_PagarActionPerformed(evt);
            }
        });

        BtnAgregar_Licencia.setBackground(new java.awt.Color(51, 204, 0));
        BtnAgregar_Licencia.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnAgregar_Licencia.setForeground(new java.awt.Color(255, 255, 255));
        BtnAgregar_Licencia.setIcon(new javax.swing.ImageIcon(getClass().getResource("/practicafinal/add_32x32.png"))); // NOI18N
        BtnAgregar_Licencia.setText(" Agregar Licencia");
        BtnAgregar_Licencia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAgregar_LicenciaActionPerformed(evt);
            }
        });

        LblTiempo_De_Licencia.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        LblTiempo_De_Licencia.setForeground(new java.awt.Color(255, 255, 255));
        LblTiempo_De_Licencia.setText("Tiempo de Licencia");
        LblTiempo_De_Licencia.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        BoxSuscripcion_Licencias.setBackground(new java.awt.Color(51, 204, 0));
        BoxSuscripcion_Licencias.setFont(new java.awt.Font("Consolas", 1, 12)); // NOI18N
        BoxSuscripcion_Licencias.setForeground(new java.awt.Color(255, 255, 255));
        BoxSuscripcion_Licencias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--Selecciona--", "(1) Mes", "(3) Meses", "(6) Meses", "(12) Meses", "Vitalicio" }));
        BoxSuscripcion_Licencias.setToolTipText("");
        BoxSuscripcion_Licencias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BoxSuscripcion_LicenciasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Pnl2Layout = new javax.swing.GroupLayout(Pnl2);
        Pnl2.setLayout(Pnl2Layout);
        Pnl2Layout.setHorizontalGroup(
            Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Separador1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(Pnl2Layout.createSequentialGroup()
                .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Pnl2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(LblSistemas_Licencias)
                            .addComponent(LblCantidad_Licencias))
                        .addGap(18, 18, 18)
                        .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(TxtNumero_Licencias, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BoxSeleccionar_Sistema, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(139, 139, 139)
                        .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(Pnl2Layout.createSequentialGroup()
                                .addComponent(LblTiempo_De_Licencia)
                                .addGap(18, 18, 18)
                                .addComponent(BoxSuscripcion_Licencias, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(Pnl2Layout.createSequentialGroup()
                                .addComponent(LblPrecio_Pagar)
                                .addGap(18, 18, 18)
                                .addComponent(TxtPrecio_Pagar, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(Pnl2Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(LblIdentificacionRNC, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(TxtIdentificacionRNC1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(79, 79, 79)
                        .addComponent(LblNombreRazonSocial)
                        .addGap(18, 18, 18)
                        .addComponent(TxtNombreRazonSocial, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(Pnl2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LblSeleccion_De_Software_Y_Licencias))
                    .addGroup(Pnl2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LblDatosDelCliente))
                    .addGroup(Pnl2Layout.createSequentialGroup()
                        .addGap(341, 341, 341)
                        .addComponent(BtnAgregar_Licencia)))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        Pnl2Layout.setVerticalGroup(
            Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, Pnl2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LblDatosDelCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblIdentificacionRNC, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(TxtNombreRazonSocial)
                        .addComponent(LblNombreRazonSocial)
                        .addComponent(TxtIdentificacionRNC1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Separador1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LblSeleccion_De_Software_Y_Licencias)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblSistemas_Licencias)
                    .addComponent(BoxSeleccionar_Sistema, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblTiempo_De_Licencia)
                    .addComponent(BoxSuscripcion_Licencias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(Pnl2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblPrecio_Pagar)
                    .addComponent(TxtPrecio_Pagar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblCantidad_Licencias)
                    .addComponent(TxtNumero_Licencias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BtnAgregar_Licencia)
                .addGap(13, 13, 13))
        );

        Pnl1.add(Pnl2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 850, 230));

        jTable1.setBackground(new java.awt.Color(204, 204, 204));
        jTable1.setBorder(new javax.swing.border.MatteBorder(new javax.swing.ImageIcon(getClass().getResource("/practicafinal/logo A&V Solutions 2.png")))); // NOI18N
        jTable1.setFont(new java.awt.Font("Consolas", 1, 14)); // NOI18N
        jTable1.setForeground(new java.awt.Color(51, 204, 0));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "RNC", "Sistema / Servicio", "Tiempo de Licencia", "Precio Unitario", "Cantidad Licencias", "SubTotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.setToolTipText("");
        jScrollPane1.setViewportView(jTable1);

        Pnl1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 230, 850, 220));

        Pnl3.setBackground(new java.awt.Color(0, 102, 153));
        Pnl3.setForeground(new java.awt.Color(255, 255, 255));

        BtnEliminarSeleccionado.setBackground(new java.awt.Color(51, 204, 0));
        BtnEliminarSeleccionado.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnEliminarSeleccionado.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminarSeleccionado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/practicafinal/delete_32x32.png"))); // NOI18N
        BtnEliminarSeleccionado.setText("Eliminar Seleccionado");
        BtnEliminarSeleccionado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEliminarSeleccionadoActionPerformed(evt);
            }
        });

        BtnProcesarVenta.setBackground(new java.awt.Color(51, 204, 0));
        BtnProcesarVenta.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        BtnProcesarVenta.setForeground(new java.awt.Color(255, 255, 255));
        BtnProcesarVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/practicafinal/cart_32x32.png"))); // NOI18N
        BtnProcesarVenta.setText("Procesar Venta");
        BtnProcesarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnProcesarVentaActionPerformed(evt);
            }
        });

        LblTotalContratado.setBackground(new java.awt.Color(255, 255, 255));
        LblTotalContratado.setFont(new java.awt.Font("Consolas", 1, 14)); // NOI18N
        LblTotalContratado.setForeground(new java.awt.Color(255, 255, 255));
        LblTotalContratado.setText("Total Contratado: $0.00");
        LblTotalContratado.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout Pnl3Layout = new javax.swing.GroupLayout(Pnl3);
        Pnl3.setLayout(Pnl3Layout);
        Pnl3Layout.setHorizontalGroup(
            Pnl3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Pnl3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnEliminarSeleccionado, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(121, 121, 121)
                .addComponent(LblTotalContratado)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 133, Short.MAX_VALUE)
                .addComponent(BtnProcesarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        Pnl3Layout.setVerticalGroup(
            Pnl3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Pnl3Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addGroup(Pnl3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnEliminarSeleccionado)
                    .addComponent(BtnProcesarVenta)
                    .addComponent(LblTotalContratado))
                .addContainerGap())
        );

        Pnl1.add(Pnl3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 450, 850, 60));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Pnl1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Pnl1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnProcesarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnProcesarVentaActionPerformed
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay licencias agregadas para procesar.", "Tabla Vacía", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String rnc = TxtIdentificacionRNC1.getText().trim();
        String nombreCliente = TxtNombreRazonSocial.getText().trim();

        try (Connection con = Conexion.getConexion()) {
            con.setAutoCommit(false); // Iniciar transacción

            // 1. Verificar si el cliente existe, si no, registrarlo
            int idCliente = obtenerORegistrarCliente(con, rnc, nombreCliente);

            // 2. Calcular importes
            double subtotalFactura = totalGeneral;
            double itbis = subtotalFactura * 0.18;
            double totalFactura = subtotalFactura + itbis;
            String numFactura = "FAC-" + System.currentTimeMillis();

            // 3. Insertar encabezado de factura
            String sqlFactura = "INSERT INTO factura (Numero_Factura, ID_Cliente, Subtotal, ITBIS, Total) VALUES (?, ?, ?, ?, ?)";
            int idFactura = -1;

            try (PreparedStatement psF = con.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS)) {
                psF.setString(1, numFactura);
                psF.setInt(2, idCliente);
                psF.setDouble(3, subtotalFactura);
                psF.setDouble(4, itbis);
                psF.setDouble(5, totalFactura);
                psF.executeUpdate();

                ResultSet rsKeys = psF.getGeneratedKeys();
                if (rsKeys.next()) {
                    idFactura = rsKeys.getInt(1);
                }
            }

            // 4. Insertar detalles
            String sqlDetalle = "INSERT INTO detalle_factura (ID_Factura, ID_Producto, Cantidad, Precio_Unitario, Subtotal) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement psD = con.prepareStatement(sqlDetalle)) {
                for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                    int cantidad = Integer.parseInt(modeloTabla.getValueAt(i, 5).toString());
                    double precioUnit = Double.parseDouble(modeloTabla.getValueAt(i, 4).toString().replace(",", "."));
                    double subtotal = Double.parseDouble(modeloTabla.getValueAt(i, 6).toString().replace(",", "."));

                    psD.setInt(1, idFactura);
                    psD.setInt(2, 1);
                    psD.setInt(3, cantidad);
                    psD.setDouble(4, precioUnit);
                    psD.setDouble(5, subtotal);
                    psD.addBatch();
                }
                psD.executeBatch();
            }

            con.commit(); // Confirmar cambios en la BD

            JOptionPane.showMessageDialog(this,
                    "Venta procesada con exito \nNúmero Factura: " + numFactura + "\nTotal con ITBIS: $" + String.format("%.2f", totalFactura),
                    "Exito", JOptionPane.INFORMATION_MESSAGE);
            
             // Validar que la tabla no esté vacía
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Debe agregar al menos una licencia antes de procesar.");
            return;
        }

        // Generar la factura PDF
        GeneradorFactura.crearPDF(nombreCliente, rnc, modeloTabla, totalGeneral);

            // Limpiar formulario
            limpiarFormulario();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al procesar la venta: " + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
        }

    }

    private int obtenerORegistrarCliente(Connection con, String rnc, String nombre) throws SQLException {
        String sqlBuscar = "SELECT ID FROM cliente WHERE RNC_Cedula = ?";
        try (PreparedStatement ps = con.prepareStatement(sqlBuscar)) {
            ps.setString(1, rnc);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("ID");
            }
        }

        String sqlInsert = "INSERT INTO cliente (Nombre, RNC_Cedula) VALUES (?, ?)";
        try (PreparedStatement psInsert = con.prepareStatement(sqlInsert, Statement.RETURN_GENERATED_KEYS)) {
            psInsert.setString(1, nombre);
            psInsert.setString(2, rnc);
            psInsert.executeUpdate();
            ResultSet rsKey = psInsert.getGeneratedKeys();
            if (rsKey.next()) {
                return rsKey.getInt(1);
            }
        }
        return 1;

    }

    private void limpiarFormulario() {
        TxtIdentificacionRNC1.setText("");
        TxtNombreRazonSocial.setText("");
        TxtNumero_Licencias.setText("");
        TxtPrecio_Pagar.setText("");
        BoxSeleccionar_Sistema.setSelectedIndex(0);
        BoxSuscripcion_Licencias.setSelectedIndex(0);
        modeloTabla.setRowCount(0);
        actualizarTotalGeneral();


    }//GEN-LAST:event_BtnProcesarVentaActionPerformed

    private void BoxSeleccionar_SistemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BoxSeleccionar_SistemaActionPerformed
        calcularPrecioItem();
    }//GEN-LAST:event_BoxSeleccionar_SistemaActionPerformed

    private void TxtIdentificacionRNC1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtIdentificacionRNC1ActionPerformed
        buscarClientesPorRNC();
    }//GEN-LAST:event_TxtIdentificacionRNC1ActionPerformed

    private void TxtNombreRazonSocialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNombreRazonSocialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNombreRazonSocialActionPerformed

    private void TxtNumero_LicenciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNumero_LicenciasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNumero_LicenciasActionPerformed

    private void TxtPrecio_PagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtPrecio_PagarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtPrecio_PagarActionPerformed

    private void BtnAgregar_LicenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAgregar_LicenciaActionPerformed
        String rnc = TxtIdentificacionRNC1.getText().trim();
        String cliente = TxtNombreRazonSocial.getText().trim();
        String sistema = (String) BoxSeleccionar_Sistema.getSelectedItem();
        String tiempo = (String) BoxSuscripcion_Licencias.getSelectedItem();
        String cantStr = TxtNumero_Licencias.getText().trim();
        String precioStr = TxtPrecio_Pagar.getText().trim();

        if (rnc.isEmpty() || cliente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar el RNC/Cedula y Nombre del cliente", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (sistema.startsWith("--") || tiempo.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Seleccione un software y un tiempo de licencia validos", "advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantStr);
            if (cantidad <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad valida mayor a 0.", "error de entrada", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double precioUnitario = Double.parseDouble(precioStr.replace(",", "."));
        double subtotal = precioUnitario * cantidad;

        int idFila = modeloTabla.getRowCount() + 1;

        modeloTabla.addRow(new Object[]{
            idFila,
            rnc,
            sistema,
            tiempo,
            String.format("%.2f", precioUnitario),
            cantidad,
            String.format("%.2f", subtotal)
        });
        actualizarTotalGeneral();
    }//GEN-LAST:event_BtnAgregar_LicenciaActionPerformed

    private void actualizarTotalGeneral() {
        totalGeneral = 0.0;
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            // Re-asignar el correlativo ID (1, 2, 3...)
            modeloTabla.setValueAt(i + 1, i, 0);

            // Sumar subtotal
            double sub = Double.parseDouble(modeloTabla.getValueAt(i, 6).toString().replace(",", "."));
            totalGeneral += sub;
        }
        LblTotalContratado.setText(String.format("Total Contratado: $%.2f", totalGeneral));
    }

    private void BtnEliminarSeleccionadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarSeleccionadoActionPerformed
        int filaSeleccionada = jTable1.getSelectedRow();
        if (filaSeleccionada >= 0) {
            modeloTabla.removeRow(filaSeleccionada);
            actualizarTotalGeneral();
        } else {
            JOptionPane.showMessageDialog(this, "Por favor, seleccione una fila de la tabla para eliminar", "Seleccion vacia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_BtnEliminarSeleccionadoActionPerformed

    private void BoxSuscripcion_LicenciasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BoxSuscripcion_LicenciasActionPerformed
        calcularPrecioItem();
    }//GEN-LAST:event_BoxSuscripcion_LicenciasActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> BoxSeleccionar_Sistema;
    private javax.swing.JComboBox<String> BoxSuscripcion_Licencias;
    private javax.swing.JButton BtnAgregar_Licencia;
    private javax.swing.JButton BtnEliminarSeleccionado;
    private javax.swing.JButton BtnProcesarVenta;
    private javax.swing.JLabel LblCantidad_Licencias;
    private javax.swing.JLabel LblDatosDelCliente;
    private javax.swing.JLabel LblIdentificacionRNC;
    private javax.swing.JLabel LblNombreRazonSocial;
    private javax.swing.JLabel LblPrecio_Pagar;
    private javax.swing.JLabel LblSeleccion_De_Software_Y_Licencias;
    private javax.swing.JLabel LblSistemas_Licencias;
    private javax.swing.JLabel LblTiempo_De_Licencia;
    private javax.swing.JLabel LblTotalContratado;
    private javax.swing.JPanel Pnl1;
    private javax.swing.JPanel Pnl2;
    private javax.swing.JPanel Pnl3;
    private javax.swing.JSeparator Separador1;
    private javax.swing.JTextField TxtIdentificacionRNC1;
    private javax.swing.JTextField TxtNombreRazonSocial;
    private javax.swing.JTextField TxtNumero_Licencias;
    private javax.swing.JTextField TxtPrecio_Pagar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

}
